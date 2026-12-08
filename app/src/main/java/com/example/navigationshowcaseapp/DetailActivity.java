package com.example.navigationshowcaseapp;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.chip.Chip;

public class DetailActivity extends AppCompatActivity {

    public static final String ID = "id";

    private BazaPodatkov baza;
    private long id;
    private Termin termin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        baza = new BazaPodatkov(this);
        id = getIntent().getLongExtra(ID, -1);
        registerForContextMenu(findViewById(R.id.vsebina));
    }

    @Override
    protected void onResume() {
        super.onResume();
        prikazi();
    }

    private void prikazi() {
        termin = baza.vrniTermin(id);
        if (termin == null) {
            finish();
            return;
        }
        String[] kategorije = getResources().getStringArray(R.array.kategorije);
        String[] nujnosti = getResources().getStringArray(R.array.nujnosti);
        float pisava = Nastavitve.velikostPisave(this);

        ImageView slika = findViewById(R.id.slika);
        slika.setImageResource(Termin.ikona(termin.kategorija));
        Chip kategorija = findViewById(R.id.kategorija);
        kategorija.setText(kategorije[termin.kategorija]);
        kategorija.setChipIconResource(termin.priljubljen ? R.drawable.ic_zvezda : Termin.ikona(termin.kategorija));
        kategorija.setChipIconVisible(true);

        nastaviBesedilo(R.id.naslov, termin.naslov, pisava + 7);
        nastaviBesedilo(R.id.podnaslov, termin.stranka, pisava + 2);
        nastaviBesedilo(R.id.opis, termin.opis, pisava + 1);
        nastaviBesedilo(R.id.stranka, termin.stranka, pisava + 1);
        nastaviBesedilo(R.id.telefon, termin.telefon, pisava + 1);
        nastaviBesedilo(R.id.datum, Termin.lepDatum(termin.datum), pisava + 1);
        nastaviBesedilo(R.id.ura, termin.ura, pisava + 1);
        nastaviBesedilo(R.id.nujnost, nujnosti[termin.nujnost], pisava + 1);
    }

    private void nastaviBesedilo(int viewId, String besedilo, float velikost) {
        TextView textView = findViewById(viewId);
        textView.setText(besedilo);
        textView.setTextSize(velikost);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        if (termin == null) {
            return;
        }
        getMenuInflater().inflate(R.menu.context_menu, menu);
        menu.setHeaderTitle(termin.naslov);
        menu.findItem(R.id.kontekst_priljubljeno).setChecked(termin.priljubljen);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        if (termin == null) {
            return false;
        }
        return Akcije.izvedi(this, item.getItemId(), termin, this::prikazi);
    }
}
