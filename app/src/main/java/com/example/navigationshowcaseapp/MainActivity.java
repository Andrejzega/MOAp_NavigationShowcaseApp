package com.example.navigationshowcaseapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SearchView;
import androidx.core.os.LocaleListCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawer;
    private NavigationView navView;
    private TabLayout tabLayout;
    private ViewPager2 viewPager;
    private View domov;
    private VrtiljakAdapter vrtiljakAdapter;
    private BazaPodatkov baza;
    private MenuItem itemIskanje;
    private MenuItem itemPrikaz;
    private String iskanje = "";
    private boolean samoPriljubljeni = false;
    private final int[] navKategorije = {R.id.nav_strojna, R.id.nav_programska, R.id.nav_omrezje};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!AppCompatDelegate.getApplicationLocales().toLanguageTags().equals("sl")) {
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags("sl"));
        }
        setContentView(R.layout.activity_main);
        baza = new BazaPodatkov(this);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawer = findViewById(R.id.drawer_layout);
        navView = findViewById(R.id.nav_view);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawer, toolbar, R.string.predal_odpri, R.string.predal_zapri);
        drawer.setStatusBarBackgroundColor(Color.TRANSPARENT);
        drawer.addDrawerListener(toggle);
        toggle.syncState();
        navView.setNavigationItemSelectedListener(this);

        tabLayout = findViewById(R.id.tab_layout);
        viewPager = findViewById(R.id.view_pager);
        domov = findViewById(R.id.domov);
        viewPager.setAdapter(new KategorijeAdapter(this));
        String[] kategorije = getResources().getStringArray(R.array.zavihki);
        int[] ikone = {R.drawable.ic_strojna, R.drawable.ic_programska, R.drawable.ic_omrezje};
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            tab.setText(kategorije[position]);
            tab.setIcon(ikone[position]);
        }).attach();
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                if (viewPager.getVisibility() == View.VISIBLE) {
                    navView.setCheckedItem(navKategorije[position]);
                }
            }
        });

        RecyclerView vrtiljak = findViewById(R.id.vrtiljak);
        vrtiljak.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        vrtiljakAdapter = new VrtiljakAdapter(this::odpriPodrobnosti);
        vrtiljak.setAdapter(vrtiljakAdapter);
        new LinearSnapHelper().attachToRecyclerView(vrtiljak);

        findViewById(R.id.gumb_strojna).setOnClickListener(v -> odpriKategorijo(0));
        findViewById(R.id.gumb_programska).setOnClickListener(v -> odpriKategorijo(1));
        findViewById(R.id.gumb_omrezje).setOnClickListener(v -> odpriKategorijo(2));

        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(v -> odpriObrazec());

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawer.isDrawerOpen(GravityCompat.START)) {
                    drawer.closeDrawer(GravityCompat.START);
                } else if (itemIskanje != null && itemIskanje.isActionViewExpanded()) {
                    itemIskanje.collapseActionView();
                } else if (viewPager.getVisibility() == View.VISIBLE) {
                    pokaziDomov();
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                    setEnabled(true);
                }
            }
        });

        if (savedInstanceState != null && savedInstanceState.getBoolean("zavihki")) {
            odpriKategorijo(savedInstanceState.getInt("zavihek"));
        } else {
            pokaziDomov();
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean("zavihki", viewPager.getVisibility() == View.VISIBLE);
        outState.putInt("zavihek", viewPager.getCurrentItem());
    }

    @Override
    protected void onResume() {
        super.onResume();
        naloziVrtiljak();
        posodobiIkonoPrikaza();
    }

    private void naloziVrtiljak() {
        vrtiljakAdapter.nastavi(baza.prihajajociTermini(6));
    }

    public void osveziSezname() {
        for (Fragment fragment : getSupportFragmentManager().getFragments()) {
            if (fragment instanceof KategorijaFragment) {
                ((KategorijaFragment) fragment).nalozi();
            }
        }
        naloziVrtiljak();
    }

    private void pokaziDomov() {
        domov.setVisibility(View.VISIBLE);
        viewPager.setVisibility(View.GONE);
        tabLayout.setVisibility(View.GONE);
        setTitle(R.string.app_name);
        navView.setCheckedItem(R.id.nav_domov);
        naloziVrtiljak();
    }

    private void odpriKategorijo(int kategorija) {
        domov.setVisibility(View.GONE);
        viewPager.setVisibility(View.VISIBLE);
        tabLayout.setVisibility(View.VISIBLE);
        viewPager.setCurrentItem(kategorija, false);
        setTitle(R.string.naslov_kategorije);
        navView.setCheckedItem(navKategorije[kategorija]);
    }

    private void odpriPodrobnosti(Termin termin) {
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.ID, termin.id);
        startActivity(intent);
    }

    private void odpriObrazec() {
        Intent intent = new Intent(this, ObrazecActivity.class);
        if (viewPager.getVisibility() == View.VISIBLE) {
            intent.putExtra(ObrazecActivity.KATEGORIJA, viewPager.getCurrentItem());
        }
        startActivity(intent);
    }

    public String getIskanje() {
        return iskanje;
    }

    public boolean isSamoPriljubljeni() {
        return samoPriljubljeni;
    }

    private void posodobiIkonoPrikaza() {
        if (itemPrikaz != null) {
            itemPrikaz.setIcon(Nastavitve.mreza(this) ? R.drawable.ic_seznam : R.drawable.ic_mreza);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        itemIskanje = menu.findItem(R.id.akcija_iskanje);
        itemPrikaz = menu.findItem(R.id.akcija_prikaz);
        posodobiIkonoPrikaza();
        menu.findItem(R.id.akcija_samo_priljubljeni).setChecked(samoPriljubljeni);

        SearchView searchView = (SearchView) itemIskanje.getActionView();
        searchView.setQueryHint(getString(R.string.iskanje_namig));
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                searchView.clearFocus();
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                iskanje = newText;
                osveziSezname();
                return true;
            }
        });
        itemIskanje.setOnActionExpandListener(new MenuItem.OnActionExpandListener() {
            @Override
            public boolean onMenuItemActionExpand(@NonNull MenuItem item) {
                if (domov.getVisibility() == View.VISIBLE) {
                    odpriKategorijo(viewPager.getCurrentItem());
                }
                return true;
            }

            @Override
            public boolean onMenuItemActionCollapse(@NonNull MenuItem item) {
                iskanje = "";
                osveziSezname();
                return true;
            }
        });
        return true;
    }

    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        int[] razvrstitve = {R.id.razvrsti_naslov_asc, R.id.razvrsti_naslov_desc, R.id.razvrsti_datum, R.id.razvrsti_nujnost};
        menu.findItem(razvrstitve[Nastavitve.razvrstitev(this)]).setChecked(true);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.akcija_prikaz) {
            Nastavitve.shraniMreza(this, !Nastavitve.mreza(this));
            posodobiIkonoPrikaza();
            if (domov.getVisibility() == View.VISIBLE) {
                odpriKategorijo(viewPager.getCurrentItem());
            }
            osveziSezname();
            return true;
        } else if (id == R.id.akcija_dodaj) {
            odpriObrazec();
            return true;
        } else if (id == R.id.razvrsti_naslov_asc || id == R.id.razvrsti_naslov_desc || id == R.id.razvrsti_datum || id == R.id.razvrsti_nujnost) {
            int razvrstitev = 0;
            if (id == R.id.razvrsti_naslov_desc) {
                razvrstitev = 1;
            } else if (id == R.id.razvrsti_datum) {
                razvrstitev = 2;
            } else if (id == R.id.razvrsti_nujnost) {
                razvrstitev = 3;
            }
            Nastavitve.shraniRazvrstitev(this, razvrstitev);
            item.setChecked(true);
            if (domov.getVisibility() == View.VISIBLE) {
                odpriKategorijo(viewPager.getCurrentItem());
            }
            osveziSezname();
            return true;
        } else if (id == R.id.akcija_samo_priljubljeni) {
            samoPriljubljeni = !samoPriljubljeni;
            item.setChecked(samoPriljubljeni);
            if (domov.getVisibility() == View.VISIBLE) {
                odpriKategorijo(viewPager.getCurrentItem());
            }
            osveziSezname();
            return true;
        } else if (id == R.id.akcija_nastavitve) {
            startActivity(new Intent(this, NastavitveActivity.class));
            return true;
        } else if (id == R.id.akcija_o_aplikaciji) {
            Akcije.oAplikaciji(this);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        boolean oznaci = true;
        if (id == R.id.nav_domov) {
            pokaziDomov();
        } else if (id == R.id.nav_strojna) {
            odpriKategorijo(0);
        } else if (id == R.id.nav_programska) {
            odpriKategorijo(1);
        } else if (id == R.id.nav_omrezje) {
            odpriKategorijo(2);
        } else if (id == R.id.nav_priljubljeno) {
            startActivity(new Intent(this, PriljubljeniActivity.class));
            oznaci = false;
        } else if (id == R.id.nav_nastavitve) {
            startActivity(new Intent(this, NastavitveActivity.class));
            oznaci = false;
        } else if (id == R.id.nav_deli) {
            Akcije.deliAplikacijo(this);
            oznaci = false;
        } else if (id == R.id.nav_o_aplikaciji) {
            Akcije.oAplikaciji(this);
            oznaci = false;
        }
        drawer.closeDrawer(GravityCompat.START);
        return oznaci;
    }
}
