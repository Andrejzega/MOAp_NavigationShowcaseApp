package com.example.navigationshowcaseapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        int indeks = getIntent().getIntExtra("indeks", 0);
        Termin termin = Termin.termini.get(indeks);
        String[] kategorije = {getString(R.string.kategorija_strojna), getString(R.string.kategorija_programska), getString(R.string.kategorija_omrezje)};

        ImageView slika = findViewById(R.id.slika);
        TextView naslov = findViewById(R.id.naslov);
        TextView kategorija = findViewById(R.id.kategorija);
        TextView opis = findViewById(R.id.opis);
        TextView stranka = findViewById(R.id.stranka);
        TextView datum = findViewById(R.id.datum);

        slika.setImageResource(Termin.ikona(termin.kategorija));
        naslov.setText(termin.naslov);
        kategorija.setText(kategorije[termin.kategorija]);
        opis.setText(termin.opis);
        stranka.setText(termin.stranka);
        datum.setText(termin.datum);
    }
}
