package com.example.navigationshowcaseapp;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.materialswitch.MaterialSwitch;

public class NastavitveActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nastavitve);
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        MaterialSwitch stikaloTema = findViewById(R.id.stikalo_tema);
        stikaloTema.setChecked(Nastavitve.temnaTema(this));
        stikaloTema.setOnCheckedChangeListener((gumb, vklopljeno) -> {
            Nastavitve.shraniTemnaTema(this, vklopljeno);
            AppCompatDelegate.setDefaultNightMode(vklopljeno ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
        });

        RadioGroup skupinaPisava = findViewById(R.id.skupina_pisava);
        int[] gumbi = {R.id.pisava_majhna, R.id.pisava_srednja, R.id.pisava_velika};
        skupinaPisava.check(gumbi[Nastavitve.pisava(this)]);
        skupinaPisava.setOnCheckedChangeListener((skupina, izbran) -> {
            for (int i = 0; i < gumbi.length; i++) {
                if (gumbi[i] == izbran) {
                    Nastavitve.shraniPisava(this, i);
                }
            }
            Toast.makeText(this, R.string.sporocilo_nastavitve, Toast.LENGTH_SHORT).show();
        });

        Spinner izbiraPrikaz = findViewById(R.id.izbira_prikaz);
        nastaviSpinner(izbiraPrikaz, R.array.prikazi, Nastavitve.mreza(this) ? 1 : 0);
        izbiraPrikaz.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                boolean mreza = position == 1;
                if (mreza != Nastavitve.mreza(NastavitveActivity.this)) {
                    Nastavitve.shraniMreza(NastavitveActivity.this, mreza);
                    Toast.makeText(NastavitveActivity.this, R.string.sporocilo_nastavitve, Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        Spinner izbiraRazvrscanje = findViewById(R.id.izbira_razvrscanje);
        nastaviSpinner(izbiraRazvrscanje, R.array.razvrstitve, Nastavitve.razvrstitev(this));
        izbiraRazvrscanje.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position != Nastavitve.razvrstitev(NastavitveActivity.this)) {
                    Nastavitve.shraniRazvrstitev(NastavitveActivity.this, position);
                    Toast.makeText(NastavitveActivity.this, R.string.sporocilo_nastavitve, Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    private void nastaviSpinner(Spinner spinner, int moznosti, int izbrano) {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, moznosti, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner.setSelection(izbrano);
    }
}
