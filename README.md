# Servis PC

Preprosta aplikacija s termini za servis računalnikov, narejena pri predmetu MOAp (naloga Uporabniška navigacija in delo z meniji). Termini so razdeljeni v tri kategorije: **Strojna oprema**, **Programska oprema** ter **Omrežja in podatki**.

## Delovanje

- Na glavnem zaslonu so naslov, kratek opis in gumbi za kategorije.
- Stranski meni se odpre s klikom na ikono ☰ ali s potegom od levega roba. V njem so Domov, kategorije in O aplikaciji.
- Kategorije so v zavihkih, med katerimi se premikaš s klikom ali potegom levo/desno.
- Klik na termin odpre podrobnosti. Puščica v zgornji vrstici vodi nazaj na seznam.
- Dolg pritisk na termin odpre meni z možnostma **Deli** in **Kopiraj**.
- Ikona ⓘ zgoraj desno prikaže podatke o aplikaciji.

## Ikona

Bel ključ na modro-oranžnem ozadju. Za zamenjavo uredi datoteki `app/src/main/res/drawable/ic_launcher_foreground.xml` in `app/src/main/res/drawable/ic_launcher_background.xml`.

## Posnetki zaslona

| Glavni zaslon | Stranski meni | Zavihki | Poteg na drug zavihek |
|---|---|---|---|
| ![Glavni zaslon](screenshot_domov.png) | ![Stranski meni](screenshot_predal.png) | ![Zavihki](screenshot_zavihki.png) | ![Poteg](screenshot_poteg.png) |

| Kontekstni meni | Podrobnosti | O aplikaciji |
|---|---|---|
| ![Kontekstni meni](screenshot_kontekstni_meni.png) | ![Podrobnosti](screenshot_podrobnosti.png) | ![O aplikaciji](screenshot_o_aplikaciji.png) |


## Vprašanja

**1. Kateri dve osnovni obliki navigacije razlikujemo v operacijskem sistemu Android?**  
A) Back Navigation in Up Navigation.

**2. Kaj je Back Stack?**  
C) Sklad, ki hrani zgodovino aktivnosti in omogoča vračanje na predhodne aktivnosti.

**3. Kaj predstavlja Descendant Navigation?**  
B) Prehajanje z nadrejenega na podrejeni zaslon.

**4. Kaj predstavlja Ancestral Navigation?**  
D) Prehajanje s podrejenega na nadrejeni zaslon.

**5. Katero vrsto navigacije predstavlja prehajanje med zavihki?**  
A) Lateral Navigation.

**6. V kateri datoteki definiramo nadrejeno aktivnost za navigacijo Up?**  
C) AndroidManifest.xml

**7. S katerim atributom definiramo nadrejeno aktivnost?**  
B) android:parentActivityName

**8. Kateri gradnik predstavlja korenski gradnik pri implementaciji navigacijskega predala?**  
D) DrawerLayout

**9. Kaj je glavna naloga gradnika NavigationView?**  
A) Prikaz vsebine navigacijskega predala, vključno z glavo in menijskimi možnostmi.

**10. Čemu je namenjen atribut app:headerLayout v gradniku NavigationView?**  
C) Določanju postavitve glave navigacijskega predala.

**11. Čemu je namenjen atribut app:menu v gradniku NavigationView?**  
B) Povezovanju navigacijskega predala z datoteko XML, v kateri so definirane menijske možnosti.

**12. Kaj je glavna naloga gradnika TabLayout?**  
D) Prikaz in izbira zavihkov.

**13. Kateri gradnik omogoča horizontalno prehajanje med posameznimi fragmenti?**  
A) ViewPager2

**14. Kateri razred uporabimo za upravljanje fragmentov v gradniku ViewPager2?**  
C) FragmentStateAdapter

**15. Kaj je glavna naloga razreda TabLayoutMediator?**  
B) Povezovanje in sinhronizacija gradnikov TabLayout in ViewPager2.

**16. Ali naj se vsako prehajanje med zavihki obravnava kot nov vnos v Back Stack?**  
D) Ne, saj zavihki predstavljajo sorodne vsebine na isti hierarhični ravni.

**17. Kaj predstavlja način navigacije Master/Detail Flow?**  
A) Prikaz seznama elementov in podrobnosti izbranega elementa.

**18. Kateri razred uporabimo v kombinaciji z gradnikom RecyclerView za mrežni prikaz elementov?**  
C) GridLayoutManager

**19. V kateri mapi se nahajajo datoteke XML, v katerih definiramo elemente menijev?**  
B) res/menu

**20. Kaj se zgodi, ko uporabnik izvede dolg dotik oziroma dolg klik na registriranem pogledu?**  
D) Sistem pokliče metodo onCreateContextMenu(), ki jo lahko prepišemo v aktivnosti ali fragmentu.

**21. Kje praviloma registriramo kontekstni meni za gradnik v aktivnosti?**  
A) Z metodo registerForContextMenu() v metodi onCreate().

**22. V kateri metodi z uporabo razreda MenuInflater ustvarimo kontekstni meni?**  
C) onCreateContextMenu()

**23. V kateri metodi obravnavamo izbiro posamezne možnosti kontekstnega menija?**  
B) onContextItemSelected()

**24. Kakšna je glavna razlika med kontekstnim menijem in menijem z možnostmi?**  
D) Kontekstni meni omogoča operacije nad izbranim elementom, meni z možnostmi pa dostop do splošnih funkcionalnosti aktivnosti oziroma aplikacije.

**25. Katero akcijo objekta Intent uporabimo za deljenje besedila z drugimi aplikacijami?**  
A) Intent.ACTION_SEND

**26. Kateri razred uporabimo za kopiranje besedila v sistemsko odložišče?**  
C) ClipboardManager

**27. Kateri razred uporabimo za prikaz potrditvenega pogovornega okna pred brisanjem elementa?**  
B) AlertDialog.Builder

**28. Kaj predstavlja kratica CRUD?**  
D) Create, Read, Update, Delete.

**29. Kateri mehanizem je primeren za trajno shranjevanje preprostih uporabniških nastavitev aplikacije?**  
A) SharedPreferences

**30. Kaj mora aplikacija zagotoviti po dodajanju, urejanju oziroma brisanju elementa?**  
C) Shranjevanje sprememb in osvežitev vseh ustreznih prikazov.
