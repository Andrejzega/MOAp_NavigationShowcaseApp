package com.example.navigationshowcaseapp;

public class Termin {

    public long id;
    public String naslov;
    public String opis;
    public int kategorija;
    public String stranka;
    public String telefon;
    public String datum;
    public String ura;
    public int nujnost;
    public boolean priljubljen;

    public Termin() {
    }

    public Termin(String naslov, String opis, int kategorija, String stranka, String telefon, String datum, String ura, int nujnost) {
        this.naslov = naslov;
        this.opis = opis;
        this.kategorija = kategorija;
        this.stranka = stranka;
        this.telefon = telefon;
        this.datum = datum;
        this.ura = ura;
        this.nujnost = nujnost;
    }

    public static int ikona(int kategorija) {
        if (kategorija == 0) {
            return R.drawable.ic_strojna;
        } else if (kategorija == 1) {
            return R.drawable.ic_programska;
        }
        return R.drawable.ic_omrezje;
    }

    public static String lepDatum(String datum) {
        if (datum == null || datum.length() != 10) {
            return "";
        }
        String[] deli = datum.split("-");
        return deli[2] + ". " + deli[1] + ". " + deli[0];
    }
}
