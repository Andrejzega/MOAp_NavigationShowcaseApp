package com.example.navigationshowcaseapp;

import java.util.ArrayList;

public class Termin {

    public String naslov;
    public String opis;
    public int kategorija;
    public String stranka;
    public String datum;

    public Termin(String naslov, String opis, int kategorija, String stranka, String datum) {
        this.naslov = naslov;
        this.opis = opis;
        this.kategorija = kategorija;
        this.stranka = stranka;
        this.datum = datum;
    }

    public static ArrayList<Termin> termini = new ArrayList<>();

    static {
        termini.add(new Termin("Menjava zaslona prenosnika", "Lenovo ThinkPad T14 je padel s mize in ima počen zaslon. Slika je vidna samo v zgornji polovici. Stranka želi originalni zaslon in preverjanje, ali je poškodovan še kabel zaslona.", 0, "Maja Kovač", "9. 12. 2026 ob 9:00"));
        termini.add(new Termin("Čiščenje in nova termalna pasta", "Igralni računalnik se med igranjem pregreva in se sam ugasne. Potrebno je čiščenje prahu iz ventilatorjev in menjava termalne paste na procesorju.", 0, "Luka Novak", "10. 12. 2026 ob 13:30"));
        termini.add(new Termin("Nadgradnja RAM na 32 GB", "Stranka ima namizni računalnik s 16 GB pomnilnika in želi nadgradnjo na 32 GB za urejanje videa.", 0, "Tina Horvat", "11. 12. 2026 ob 10:00"));
        termini.add(new Termin("Menjava baterije prenosnika", "Baterija na prenosniku zdrži samo še pol ure in se napihuje. Potrebna je čimprejšnja zamenjava.", 0, "Marko Zupan", "15. 12. 2026 ob 15:00"));
        termini.add(new Termin("Zamenjava tipkovnice", "Na tipkovnico prenosnika se je polil čaj. Nekatere tipke ne delujejo, druge se zatikajo.", 0, "Nina Krajnc", "17. 12. 2026 ob 8:30"));
        termini.add(new Termin("Ponovna namestitev Windows 11", "Sistem se zaganja zelo počasi in občasno prikaže modri zaslon. Stranka želi čisto namestitev Windows 11.", 1, "Jure Potočnik", "9. 12. 2026 ob 11:00"));
        termini.add(new Termin("Odstranjevanje virusov", "V brskalniku se odpirajo neznane strani in pojavljajo se oglasi. Potrebno je pregledati sistem in odstraniti zlonamerno programsko opremo.", 1, "Petra Kos", "10. 12. 2026 ob 9:30"));
        termini.add(new Termin("Namestitev Microsoft Office", "Stranka je kupila licenco za Microsoft Office in potrebuje pomoč pri namestitvi in aktivaciji.", 1, "Ana Golob", "12. 12. 2026 ob 12:00"));
        termini.add(new Termin("Posodobitev gonilnikov", "Po posodobitvi sistema se igre sesuvajo. Potrebna je namestitev novih gonilnikov za grafično kartico.", 1, "Žan Vidmar", "16. 12. 2026 ob 14:00"));
        termini.add(new Termin("Pospešitev počasnega računalnika", "Računalnik se dolgo zaganja in programi se počasi odpirajo. Pregledati je treba programe ob zagonu in zasedenost diska.", 1, "Eva Mlakar", "18. 12. 2026 ob 10:30"));
        termini.add(new Termin("Reševanje podatkov z diska", "Zunanji disk s fotografijami se ne prikaže več v sistemu. Stranka nima varnostne kopije.", 2, "Rok Kralj", "9. 12. 2026 ob 14:30"));
        termini.add(new Termin("Nastavitev Wi-Fi omrežja", "Stranka je dobila nov usmerjevalnik in želi nastaviti brezžično omrežje z varnim geslom.", 2, "Sara Bizjak", "11. 12. 2026 ob 16:00"));
        termini.add(new Termin("Varnostna kopija fotografij", "Stranka želi samodejno varnostno kopiranje fotografij na zunanji disk in v oblak.", 2, "Matej Turk", "14. 12. 2026 ob 9:00"));
        termini.add(new Termin("Prenos podatkov na nov računalnik", "Na nov prenosnik je treba prenesti dokumente, fotografije in e-pošto s starega računalnika.", 2, "Klara Zajc", "15. 12. 2026 ob 11:30"));
        termini.add(new Termin("Namestitev mrežnega tiskalnika", "V manjši pisarni je treba tiskalnik povezati v omrežje, da bodo lahko tiskali vsi računalniki.", 2, "Gregor Hribar", "19. 12. 2026 ob 13:00"));
    }

    public static int ikona(int kategorija) {
        if (kategorija == 0) {
            return R.drawable.ic_strojna;
        } else if (kategorija == 1) {
            return R.drawable.ic_programska;
        }
        return R.drawable.ic_omrezje;
    }
}
