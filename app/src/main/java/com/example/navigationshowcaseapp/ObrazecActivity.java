package com.example.navigationshowcaseapp;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.Calendar;
import java.util.Locale;

public class ObrazecActivity extends AppCompatActivity {

    public static final String ID = "id";
    public static final String KATEGORIJA = "kategorija";

    private BazaPodatkov baza;
    private Termin termin;
    private TextInputLayout okvirNaslov;
    private TextInputLayout okvirStranka;
    private TextInputLayout okvirTelefon;
    private TextInputEditText vnosNaslov;
    private TextInputEditText vnosOpis;
    private TextInputEditText vnosStranka;
    private TextInputEditText vnosTelefon;
    private Spinner izbiraKategorija;
    private RadioGroup skupinaNujnost;
    private Button gumbDatum;
    private Button gumbUra;
    private String datum = "";
    private String ura = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_obrazec);
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        baza = new BazaPodatkov(this);
        okvirNaslov = findViewById(R.id.okvir_naslov);
        okvirStranka = findViewById(R.id.okvir_stranka);
        okvirTelefon = findViewById(R.id.okvir_telefon);
        vnosNaslov = findViewById(R.id.vnos_naslov);
        vnosOpis = findViewById(R.id.vnos_opis);
        vnosStranka = findViewById(R.id.vnos_stranka);
        vnosTelefon = findViewById(R.id.vnos_telefon);
        izbiraKategorija = findViewById(R.id.izbira_kategorija);
        skupinaNujnost = findViewById(R.id.skupina_nujnost);
        gumbDatum = findViewById(R.id.gumb_datum);
        gumbUra = findViewById(R.id.gumb_ura);

        ArrayAdapter<CharSequence> kategorije = ArrayAdapter.createFromResource(this, R.array.kategorije, android.R.layout.simple_spinner_item);
        kategorije.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        izbiraKategorija.setAdapter(kategorije);
        izbiraKategorija.setSelection(getIntent().getIntExtra(KATEGORIJA, 0));

        vnosNaslov.setOnFocusChangeListener((v, fokus) -> okvirNaslov.setError(null));
        vnosStranka.setOnFocusChangeListener((v, fokus) -> okvirStranka.setError(null));
        vnosTelefon.setOnFocusChangeListener((v, fokus) -> okvirTelefon.setError(null));

        gumbDatum.setOnClickListener(v -> izberiDatum());
        gumbUra.setOnClickListener(v -> izberiUro());
        findViewById(R.id.gumb_shrani).setOnClickListener(v -> shrani());

        long id = getIntent().getLongExtra(ID, -1);
        if (id != -1) {
            termin = baza.vrniTermin(id);
        }
        if (termin != null) {
            setTitle(R.string.naslov_uredi_termin);
            vnosNaslov.setText(termin.naslov);
            vnosOpis.setText(termin.opis);
            vnosStranka.setText(termin.stranka);
            vnosTelefon.setText(termin.telefon);
            izbiraKategorija.setSelection(termin.kategorija);
            int[] gumbi = {R.id.nujnost_nizka, R.id.nujnost_srednja, R.id.nujnost_visoka};
            skupinaNujnost.check(gumbi[termin.nujnost]);
            datum = termin.datum;
            ura = termin.ura;
        } else {
            setTitle(R.string.naslov_nov_termin);
        }
        if (savedInstanceState != null) {
            datum = savedInstanceState.getString("datum", datum);
            ura = savedInstanceState.getString("ura", ura);
        }
        posodobiGumbe();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("datum", datum);
        outState.putString("ura", ura);
    }

    private void posodobiGumbe() {
        if (!datum.isEmpty()) {
            gumbDatum.setText(Termin.lepDatum(datum));
        }
        if (!ura.isEmpty()) {
            gumbUra.setText(ura);
        }
    }

    private void izberiDatum() {
        Calendar koledar = Calendar.getInstance();
        int leto = koledar.get(Calendar.YEAR);
        int mesec = koledar.get(Calendar.MONTH);
        int dan = koledar.get(Calendar.DAY_OF_MONTH);
        if (!datum.isEmpty()) {
            String[] deli = datum.split("-");
            leto = Integer.parseInt(deli[0]);
            mesec = Integer.parseInt(deli[1]) - 1;
            dan = Integer.parseInt(deli[2]);
        }
        DatePickerDialog dialog = new DatePickerDialog(this, (view, l, m, d) -> {
            datum = String.format(Locale.US, "%04d-%02d-%02d", l, m + 1, d);
            posodobiGumbe();
        }, leto, mesec, dan);
        dialog.show();
    }

    private void izberiUro() {
        int uraIzbira = 9;
        int minuta = 0;
        if (!ura.isEmpty()) {
            String[] deli = ura.split(":");
            uraIzbira = Integer.parseInt(deli[0]);
            minuta = Integer.parseInt(deli[1]);
        }
        TimePickerDialog dialog = new TimePickerDialog(this, (view, h, m) -> {
            ura = String.format(Locale.US, "%02d:%02d", h, m);
            posodobiGumbe();
        }, uraIzbira, minuta, true);
        dialog.show();
    }

    private String besedilo(TextInputEditText vnos) {
        return vnos.getText() == null ? "" : vnos.getText().toString().trim();
    }

    private void shrani() {
        String naslov = besedilo(vnosNaslov);
        String opis = besedilo(vnosOpis);
        String stranka = besedilo(vnosStranka);
        String telefon = besedilo(vnosTelefon);
        boolean pravilno = true;

        okvirNaslov.setError(null);
        okvirStranka.setError(null);
        okvirTelefon.setError(null);
        if (naslov.isEmpty()) {
            okvirNaslov.setError(getString(R.string.napaka_obvezno));
            pravilno = false;
        }
        if (stranka.isEmpty()) {
            okvirStranka.setError(getString(R.string.napaka_obvezno));
            pravilno = false;
        }
        if (telefon.isEmpty()) {
            okvirTelefon.setError(getString(R.string.napaka_obvezno));
            pravilno = false;
        } else if (telefon.replace(" ", "").length() < 6 || !Patterns.PHONE.matcher(telefon).matches()) {
            okvirTelefon.setError(getString(R.string.napaka_telefon));
            pravilno = false;
        }
        if (!pravilno) {
            Toast.makeText(this, R.string.napaka_obrazec, Toast.LENGTH_SHORT).show();
            return;
        }
        if (datum.isEmpty() || ura.isEmpty()) {
            Toast.makeText(this, R.string.napaka_termin, Toast.LENGTH_SHORT).show();
            return;
        }

        int nujnost = 1;
        if (skupinaNujnost.getCheckedRadioButtonId() == R.id.nujnost_nizka) {
            nujnost = 0;
        } else if (skupinaNujnost.getCheckedRadioButtonId() == R.id.nujnost_visoka) {
            nujnost = 2;
        }

        if (termin == null) {
            Termin nov = new Termin(naslov, opis, izbiraKategorija.getSelectedItemPosition(), stranka, telefon, datum, ura, nujnost);
            baza.dodaj(nov);
            Toast.makeText(this, R.string.sporocilo_shranjeno, Toast.LENGTH_SHORT).show();
        } else {
            termin.naslov = naslov;
            termin.opis = opis;
            termin.kategorija = izbiraKategorija.getSelectedItemPosition();
            termin.stranka = stranka;
            termin.telefon = telefon;
            termin.datum = datum;
            termin.ura = ura;
            termin.nujnost = nujnost;
            baza.posodobi(termin);
            Toast.makeText(this, R.string.sporocilo_posodobljeno, Toast.LENGTH_SHORT).show();
        }
        finish();
    }
}
