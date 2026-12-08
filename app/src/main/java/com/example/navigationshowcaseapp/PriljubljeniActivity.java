package com.example.navigationshowcaseapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;

import java.util.List;

public class PriljubljeniActivity extends AppCompatActivity implements TerminAdapter.Poslusalec {

    private BazaPodatkov baza;
    private TerminAdapter adapter;
    private TextView prazno;
    private long izbranId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_priljubljeni);
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        baza = new BazaPodatkov(this);
        prazno = findViewById(R.id.prazno);
        RecyclerView seznam = findViewById(R.id.seznam);
        seznam.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TerminAdapter(this);
        seznam.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        nalozi();
    }

    private void nalozi() {
        List<Termin> termini = baza.vrniTermine(-1, true, "", Nastavitve.razvrstitev(this));
        adapter.nastavi(termini, false, Nastavitve.velikostPisave(this));
        prazno.setVisibility(termini.isEmpty() ? View.VISIBLE : View.GONE);
    }

    @Override
    public void obKliku(Termin termin) {
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.ID, termin.id);
        startActivity(intent);
    }

    @Override
    public void registriraj(View view) {
        registerForContextMenu(view);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        izbranId = (long) v.getTag();
        Termin termin = baza.vrniTermin(izbranId);
        if (termin == null) {
            return;
        }
        getMenuInflater().inflate(R.menu.context_menu, menu);
        menu.setHeaderTitle(termin.naslov);
        menu.findItem(R.id.kontekst_priljubljeno).setChecked(termin.priljubljen);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        Termin termin = baza.vrniTermin(izbranId);
        if (termin == null) {
            return false;
        }
        return Akcije.izvedi(this, item.getItemId(), termin, this::nalozi);
    }
}
