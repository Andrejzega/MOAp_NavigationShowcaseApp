package com.example.navigationshowcaseapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.text.Collator;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class BazaPodatkov extends SQLiteOpenHelper {

    private static final String IME_BAZE = "servis.db";
    private static final int VERZIJA = 1;
    private static final String TABELA = "termini";

    public BazaPodatkov(Context context) {
        super(context, IME_BAZE, null, VERZIJA);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABELA + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "naslov TEXT NOT NULL, "
                + "opis TEXT, "
                + "kategorija INTEGER, "
                + "stranka TEXT, "
                + "telefon TEXT, "
                + "datum TEXT, "
                + "ura TEXT, "
                + "nujnost INTEGER, "
                + "priljubljen INTEGER DEFAULT 0)");

        List<Termin> zacetni = new ArrayList<>();
        zacetni.add(new Termin("Menjava zaslona prenosnika", "Lenovo ThinkPad T14 je padel s mize in ima počen zaslon. Slika je vidna samo v zgornji polovici. Stranka želi originalni zaslon in preverjanje, ali je poškodovan še kabel zaslona.", 0, "Maja Kovač", "041 234 567", "2026-12-09", "09:00", 2));
        zacetni.add(new Termin("Čiščenje in nova termalna pasta", "Igralni računalnik se med igranjem pregreva in se sam ugasne. Potrebno je čiščenje prahu iz ventilatorjev, menjava termalne paste na procesorju in test temperatur pod obremenitvijo.", 0, "Luka Novak", "031 555 120", "2026-12-10", "13:30", 1));
        zacetni.add(new Termin("Nadgradnja RAM na 32 GB", "Stranka ima namizni računalnik s 16 GB pomnilnika in želi nadgradnjo na 32 GB za urejanje videa. Preveriti je treba združljivost modulov z matično ploščo.", 0, "Tina Horvat", "040 777 321", "2026-12-11", "10:00", 0));
        zacetni.add(new Termin("Menjava baterije prenosnika", "Baterija na prenosniku zdrži samo še pol ure in se napihuje. Potrebna je čimprejšnja zamenjava, saj napihnjena baterija lahko poškoduje ohišje.", 0, "Marko Zupan", "051 300 400", "2026-12-15", "15:00", 1));
        zacetni.add(new Termin("Zamenjava tipkovnice", "Na tipkovnico prenosnika se je polil čaj. Nekatere tipke ne delujejo, druge se zatikajo. Pred menjavo je treba preveriti še matično ploščo.", 0, "Nina Krajnc", "041 909 808", "2026-12-17", "08:30", 2));
        zacetni.add(new Termin("Ponovna namestitev Windows 11", "Sistem se zaganja zelo počasi in občasno prikaže modri zaslon. Stranka želi čisto namestitev Windows 11 in prenos osebnih datotek nazaj na računalnik.", 1, "Jure Potočnik", "031 222 333", "2026-12-09", "11:00", 1));
        zacetni.add(new Termin("Odstranjevanje virusov", "V brskalniku se odpirajo neznane strani in pojavljajo se oglasi. Potrebno je pregledati sistem, odstraniti zlonamerno programsko opremo in nastaviti protivirusni program.", 1, "Petra Kos", "040 123 987", "2026-12-10", "09:30", 2));
        zacetni.add(new Termin("Namestitev Microsoft Office", "Stranka je kupila licenco za Microsoft Office in potrebuje pomoč pri namestitvi in aktivaciji ter nastavitvi Outlooka za službeni e-poštni račun.", 1, "Ana Golob", "051 444 222", "2026-12-12", "12:00", 0));
        zacetni.add(new Termin("Posodobitev gonilnikov grafične kartice", "Po posodobitvi sistema se igre sesuvajo. Potrebna je odstranitev starih gonilnikov in namestitev najnovejše različice za grafično kartico.", 1, "Žan Vidmar", "041 616 161", "2026-12-16", "14:00", 0));
        zacetni.add(new Termin("Pospešitev počasnega računalnika", "Računalnik se dolgo zaganja in programi se počasi odpirajo. Pregledati je treba programe ob zagonu, zasedenost diska in po potrebi predlagati menjavo diska za SSD.", 1, "Eva Mlakar", "031 808 909", "2026-12-18", "10:30", 1));
        zacetni.add(new Termin("Reševanje podatkov z diska", "Zunanji disk s fotografijami se ne prikaže več v sistemu. Stranka nima varnostne kopije, zato je treba poskusiti rešiti čim več podatkov.", 2, "Rok Kralj", "040 505 606", "2026-12-09", "14:30", 2));
        zacetni.add(new Termin("Nastavitev domačega Wi-Fi omrežja", "Stranka je dobila nov usmerjevalnik in želi nastaviti brezžično omrežje z varnim geslom ter povezati vse naprave v hiši.", 2, "Sara Bizjak", "051 707 808", "2026-12-11", "16:00", 1));
        zacetni.add(new Termin("Varnostna kopija fotografij", "Stranka želi redno samodejno varnostno kopiranje fotografij na zunanji disk in v oblak. Nastaviti je treba program za kopiranje in razložiti postopek obnove.", 2, "Matej Turk", "041 321 654", "2026-12-14", "09:00", 0));
        zacetni.add(new Termin("Prenos podatkov na nov računalnik", "Stranka je kupila nov prenosnik. Na novega je treba prenesti dokumente, fotografije, zaznamke brskalnika in e-pošto s starega računalnika.", 2, "Klara Zajc", "031 147 258", "2026-12-15", "11:30", 1));
        zacetni.add(new Termin("Namestitev mrežnega tiskalnika", "V manjši pisarni je treba tiskalnik povezati v omrežje, da bodo lahko tiskali vsi trije računalniki in prenosniki zaposlenih.", 2, "Gregor Hribar", "040 963 852", "2026-12-19", "13:00", 0));

        for (Termin t : zacetni) {
            db.insert(TABELA, null, vrednosti(t));
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int staraVerzija, int novaVerzija) {
        db.execSQL("DROP TABLE IF EXISTS " + TABELA);
        onCreate(db);
    }

    private ContentValues vrednosti(Termin t) {
        ContentValues v = new ContentValues();
        v.put("naslov", t.naslov);
        v.put("opis", t.opis);
        v.put("kategorija", t.kategorija);
        v.put("stranka", t.stranka);
        v.put("telefon", t.telefon);
        v.put("datum", t.datum);
        v.put("ura", t.ura);
        v.put("nujnost", t.nujnost);
        v.put("priljubljen", t.priljubljen ? 1 : 0);
        return v;
    }

    private Termin preberi(Cursor c) {
        Termin t = new Termin();
        t.id = c.getLong(c.getColumnIndexOrThrow("id"));
        t.naslov = c.getString(c.getColumnIndexOrThrow("naslov"));
        t.opis = c.getString(c.getColumnIndexOrThrow("opis"));
        t.kategorija = c.getInt(c.getColumnIndexOrThrow("kategorija"));
        t.stranka = c.getString(c.getColumnIndexOrThrow("stranka"));
        t.telefon = c.getString(c.getColumnIndexOrThrow("telefon"));
        t.datum = c.getString(c.getColumnIndexOrThrow("datum"));
        t.ura = c.getString(c.getColumnIndexOrThrow("ura"));
        t.nujnost = c.getInt(c.getColumnIndexOrThrow("nujnost"));
        t.priljubljen = c.getInt(c.getColumnIndexOrThrow("priljubljen")) == 1;
        return t;
    }

    public List<Termin> vrniTermine(int kategorija, boolean samoPriljubljeni, String iskanje, int razvrstitev) {
        String pogoj = "1 = 1";
        List<String> argumenti = new ArrayList<>();
        if (kategorija >= 0) {
            pogoj += " AND kategorija = ?";
            argumenti.add(String.valueOf(kategorija));
        }
        if (samoPriljubljeni) {
            pogoj += " AND priljubljen = 1";
        }
        if (iskanje != null && !iskanje.trim().isEmpty()) {
            pogoj += " AND (naslov LIKE ? OR opis LIKE ?)";
            argumenti.add("%" + iskanje.trim() + "%");
            argumenti.add("%" + iskanje.trim() + "%");
        }
        String vrstniRed = "datum ASC, ura ASC";
        if (razvrstitev == 3) {
            vrstniRed = "nujnost DESC, datum ASC, ura ASC";
        }

        List<Termin> termini = new ArrayList<>();
        Cursor c = getReadableDatabase().query(TABELA, null, pogoj, argumenti.toArray(new String[0]), null, null, vrstniRed);
        while (c.moveToNext()) {
            termini.add(preberi(c));
        }
        c.close();

        if (razvrstitev == 0 || razvrstitev == 1) {
            Collator collator = Collator.getInstance(Locale.forLanguageTag("sl-SI"));
            termini.sort((a, b) -> collator.compare(a.naslov, b.naslov));
            if (razvrstitev == 1) {
                Collections.reverse(termini);
            }
        }
        return termini;
    }

    public List<Termin> prihajajociTermini(int stevilo) {
        String danes = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
        List<Termin> termini = new ArrayList<>();
        Cursor c = getReadableDatabase().query(TABELA, null, "datum >= ?", new String[]{danes}, null, null, "datum ASC, ura ASC", String.valueOf(stevilo));
        while (c.moveToNext()) {
            termini.add(preberi(c));
        }
        c.close();
        return termini;
    }

    public Termin vrniTermin(long id) {
        Termin t = null;
        Cursor c = getReadableDatabase().query(TABELA, null, "id = ?", new String[]{String.valueOf(id)}, null, null, null);
        if (c.moveToFirst()) {
            t = preberi(c);
        }
        c.close();
        return t;
    }

    public long dodaj(Termin t) {
        return getWritableDatabase().insert(TABELA, null, vrednosti(t));
    }

    public void posodobi(Termin t) {
        getWritableDatabase().update(TABELA, vrednosti(t), "id = ?", new String[]{String.valueOf(t.id)});
    }

    public void izbrisi(long id) {
        getWritableDatabase().delete(TABELA, "id = ?", new String[]{String.valueOf(id)});
    }

    public void nastaviPriljubljen(long id, boolean priljubljen) {
        ContentValues v = new ContentValues();
        v.put("priljubljen", priljubljen ? 1 : 0);
        getWritableDatabase().update(TABELA, v, "id = ?", new String[]{String.valueOf(id)});
    }
}
