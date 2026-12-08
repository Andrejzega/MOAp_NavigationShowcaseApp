# Servis PC

Aplikacija za naročanje na servis računalnikov, narejena pri predmetu MOAp (naloga Uporabniška navigacija in delo z meniji). Termini strank so razdeljeni v tri kategorije: **Strojna oprema**, **Programska oprema** ter **Omrežja in podatki**.

## Delovanje

- Na glavnem zaslonu so opis aplikacije, vrtiljak s prihajajočimi termini in gumbi za kategorije.
- Stranski meni se odpre s klikom na ikono ☰ ali s potegom od levega roba. V njem so Domov, kategorije, Priljubljeno, Nastavitve, Deli aplikacijo in O aplikaciji.
- Kategorije so prikazane v zavihkih, med katerimi se premikaš s klikom ali potegom levo/desno.
- Termine lahko gledaš kot seznam ali kot mrežo (ikona v zgornji vrstici).
- Klik na termin odpre podrobnosti. Puščica nazaj v zgornji vrstici vodi na glavni zaslon, sistemski gumb Nazaj pa na prejšnji zaslon.
- Dolg pritisk na termin (ali na podrobnosti) odpre meni: **Uredi**, **Deli**, **Izbriši**, **Priljubljeno** in **Kopiraj**.
- Z gumbom + dodaš nov termin. V obrazec vpišeš naslov, opis, stranko in telefon, izbereš kategorijo, nujnost ter datum in uro. Obvezna polja se preverijo pred shranjevanjem.
- V meniju zgoraj desno so iskanje, dodajanje, razvrščanje (po naslovu A–Ž, Ž–A, datumu ali nujnosti), prikaz samo priljubljenih, nastavitve in podatki o aplikaciji.
- V nastavitvah izbereš temno temo, velikost pisave, privzeti prikaz in privzeto razvrščanje.
- Vsi termini, priljubljeni in nastavitve se shranijo in ostanejo tudi po ponovnem zagonu aplikacije.

## Ikona

Bel ključ na modro-oranžnem ozadju. Za zamenjavo uredi datoteki `app/src/main/res/drawable/ic_launcher_foreground.xml` in `app/src/main/res/drawable/ic_launcher_background.xml` (uporabljata ju `app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml` in `ic_launcher_round.xml`).

## Posnetki zaslona

| Glavni zaslon | Stranski meni | Zavihki | Mreža |
|---|---|---|---|
| ![Glavni zaslon](screenshot_domov.png) | ![Stranski meni](screenshot_predal.png) | ![Zavihki](screenshot_zavihki.png) | ![Mreža](screenshot_mreza.png) |

| Kontekstni meni | Podrobnosti | Meni na podrobnostih | Brisanje |
|---|---|---|---|
| ![Kontekstni meni](screenshot_kontekstni_meni.png) | ![Podrobnosti](screenshot_podrobnosti.png) | ![Meni na podrobnostih](screenshot_podrobnosti_meni.png) | ![Brisanje](screenshot_brisanje.png) |

| Nov termin | Preverjanje polj | Izbira datuma | Urejanje |
|---|---|---|---|
| ![Nov termin](screenshot_obrazec.png) | ![Preverjanje polj](screenshot_preverjanje.png) | ![Izbira datuma](screenshot_izbira_datuma.png) | ![Urejanje](screenshot_uredi.png) |

| Meni z možnostmi | Razvrščanje | Iskanje | Priljubljeni |
|---|---|---|---|
| ![Meni z možnostmi](screenshot_meni_moznosti.png) | ![Razvrščanje](screenshot_razvrsti.png) | ![Iskanje](screenshot_iskanje.png) | ![Priljubljeni](screenshot_priljubljeni.png) |

| Nastavitve | Temna tema | O aplikaciji | Deljenje |
|---|---|---|---|
| ![Nastavitve](screenshot_nastavitve.png) | ![Temna tema](screenshot_temna_tema.png) | ![O aplikaciji](screenshot_o_aplikaciji.png) | ![Deljenje](screenshot_deli.png) |
