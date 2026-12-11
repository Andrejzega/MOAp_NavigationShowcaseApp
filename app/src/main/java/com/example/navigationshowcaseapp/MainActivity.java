package com.example.navigationshowcaseapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawer;
    private TabLayout tabLayout;
    private ViewPager2 viewPager;
    private View domov;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawer = findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawer, toolbar, R.string.predal_odpri, R.string.predal_zapri);
        drawer.addDrawerListener(toggle);
        toggle.syncState();
        NavigationView navView = findViewById(R.id.nav_view);
        navView.setNavigationItemSelectedListener(this);

        domov = findViewById(R.id.domov);
        tabLayout = findViewById(R.id.tab_layout);
        viewPager = findViewById(R.id.view_pager);
        viewPager.setAdapter(new KategorijeAdapter(this));

        String[] zavihki = {getString(R.string.zavihek_strojna), getString(R.string.zavihek_programska), getString(R.string.zavihek_omrezje)};
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> tab.setText(zavihki[position])).attach();

        findViewById(R.id.gumb_strojna).setOnClickListener(v -> odpriKategorijo(0));
        findViewById(R.id.gumb_programska).setOnClickListener(v -> odpriKategorijo(1));
        findViewById(R.id.gumb_omrezje).setOnClickListener(v -> odpriKategorijo(2));

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawer.isDrawerOpen(GravityCompat.START)) {
                    drawer.closeDrawer(GravityCompat.START);
                } else if (viewPager.getVisibility() == View.VISIBLE) {
                    pokaziDomov();
                } else {
                    finish();
                }
            }
        });
    }

    private void pokaziDomov() {
        domov.setVisibility(View.VISIBLE);
        tabLayout.setVisibility(View.GONE);
        viewPager.setVisibility(View.GONE);
    }

    private void odpriKategorijo(int kategorija) {
        domov.setVisibility(View.GONE);
        tabLayout.setVisibility(View.VISIBLE);
        viewPager.setVisibility(View.VISIBLE);
        viewPager.setCurrentItem(kategorija, false);
    }

    private void oAplikaciji() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.naslov_o_aplikaciji)
                .setMessage(R.string.o_aplikaciji_besedilo)
                .setPositiveButton(R.string.gumb_v_redu, null)
                .show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.akcija_o_aplikaciji) {
            oAplikaciji();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_domov) {
            pokaziDomov();
        } else if (id == R.id.nav_strojna) {
            odpriKategorijo(0);
        } else if (id == R.id.nav_programska) {
            odpriKategorijo(1);
        } else if (id == R.id.nav_omrezje) {
            odpriKategorijo(2);
        } else if (id == R.id.nav_o_aplikaciji) {
            oAplikaciji();
        }
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }

}
