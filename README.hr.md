[English](README.md) · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · [Deutsch](README.de.md) · [Magyar](README.hu.md) · [Українська](README.uk.md) · [Romani čhib](README.rmy.md) · [Türkçe](README.tr.md) · [Qırımtatarca](README.crh.md) · [Русский](README.ru.md) · [Српски](README.sr.md) · [Slovenčina](README.sk.md) · [Български](README.bg.md) · **Hrvatski** · [Ελληνικά](README.el.md) · [ייִדיש](README.yi.md) · [Čeština](README.cs.md) · [Polski](README.pl.md) · [Հայերեն](README.hy.md) · [Русиньскый язык](README.rue.md) · [Shqip](README.sq.md) · [Македонски](README.mk.md) · [Esperanto](README.eo.md) · [Latina](README.la.md)

# LUSTRUM

> **Vratite svoj telefon sebi. Ništa ga ne napušta.**

LUSTRUM pronalazi smeće, duplikate, slične fotografije i ostatke aplikacija — i briše ih samo uz vaše odobrenje. Nema dopuštenje INTERNET, pa fizički ne može nikamo ništa poslati.

**Verzija: 0.8.0 · Zadnje ažuriranje: 26. studenoga 2026**

[lustrum.chiuta.ro/](https://lustrum.chiuta.ro/)

## Što radi

- **Pohrana na prvi pogled** — Iskorišteni i slobodni prostor, razvrstan na slike, video, audio, dokumente i arhive.
- **Velike, stare i nepotrebne datoteke** — Datoteke veće od 50 MB, nedirnute godinu dana, privremene datoteke, sličice, smeće i prekinuta preuzimanja.
- **Točni duplikati** — Uspoređuju se po veličini, zatim brzim otiskom, pa potpunim SHA-256. Prema zadanim postavkama zadržava se najstarija kopija.
- **Slične fotografije** — Perceptivno heširanje pronalazi smanjene, ponovno spremljene i ponovljene snimke, grupirane bez lančanog povezivanja. Svaku grupu pregledavate sami; prema zadanim postavkama zadržava se najveća kopija.
- **Ostaci aplikacija** — Mape koje su ostale iza aplikacija deinstaliranih davno, plus prazne mape.
- **Kompresija fotografija** — Ponovno kodira velike JPEG datoteke i zamjenjuje ih samo ako je rezultat barem 20% manji. EXIF se zadržava; Motion Photos i HDR snimke se preskaču.
- **Aplikacije, predmemorije i nekorištene** — Veličina predmemorije po aplikaciji, datum zadnje uporabe, jedan dodir do njezinih postavki ili do deinstalacije.
- **Stanje uređaja** — RAM, razina i temperatura baterije — samo za čitanje, informativno.
- **Mutne i tamne fotografije** — Mjeri oštrinu i svjetlinu na maloj kopiji svake fotografije i navodi vjerojatne loše snimke da ih pregledate.
- **Sigurno brisanje uz poništavanje** — Neobvezna LUSTRUM kanta: izbrisane datoteke čekaju 30 dana i mogu se vratiti; prostor se oslobađa kad je ispraznite.
- **Pregledi i najveće mape** — Sličice u svakom popisu, poredak mapa koje troše vašu pohranu i zbroj onoga što ste oslobodili.
- **Swiper** — Prolazite kroz fotografije i videozapise jedan po jedan, najstarije prvo: povucite ulijevo za brisanje, udesno za zadržavanje. Ništa se ne uklanja dok na kraju ne potvrdite.
- **Zakazano čišćenje** — Tjedno ili mjesečno, u pozadini, uz dobru bateriju: obavijest ili automatsko čišćenje samo očitog smeća starijeg od 24 sata. Očišćene datoteke uvijek prvo idu u 30-dnevnu LUSTRUM kantu.
- **Najbolja fotografija i slični videozapisi** — U svakoj grupi sličnih fotografija prvo se predlaže najoštrija kopija. Slični videozapisi uspoređuju se prema srednjem kadru i gotovo istom trajanju.
- **Sustavno potpomognuto čišćenje predmemorije** — Traži od Androida da oslobodi predmemorirane podatke drugih aplikacija putem zahtjeva za pohranom. Rezultati se razlikuju po uređaju; nema čarolije na razini roota. Na rootanim telefonima koristi i root za brisanje svih predmemorija.

## Pogledajte u radu

Stvarne snimke zaslona i snimke zaslona u pokretu LUSTRUM-a na Android emulatoru s generiranim uzorcima datoteka — ne na fizičkom telefonu.

![Početni zaslon: pohrana na prvi pogled i skeniranje jednim dodirom](media/home-after.png)
![Pronađene nepotrebne datoteke, spremne za pregled](media/files-junk.png)
![Identične datoteke, jedna kopija zadržana po grupi](media/dupes-exact.png)
![Slične fotografije: najoštrija kopija se zadržava](media/dupes-similar.png)
![Swiper: povucite za zadržavanje ili brisanje, ništa se ne uklanja dok ne potvrdite](media/swiper-marked.png)
![Zakazano čišćenje, sigurno brisanje i čišćenje predmemorije](media/schedule.png)

**Kratki demo videozapisi:** [▶ Skeniranje telefona](media/scan.mp4) · [▶ Pronalaženje duplikata](media/dupes.mp4) · [▶ Swiper u akciji](media/swiper.mp4) · [▶ Zakazivanje automatskog čišćenja](media/schedule.mp4)

## Privatno po konstrukciji

Većina čistača zarađuje na oglasima i podacima. LUSTRUM je izgrađen obrnuto.

- Nema dopuštenja INTERNET u manifestu — možete to provjeriti u informacijama o aplikaciji u svom sustavu.
- Nema računa, nema analitike, nema oglasa, nema poziva na kupnju.
- Svako brisanje prvo se potvrđuje; brisanje medija ide kroz Androidov vlastiti sistemski dijalog.
- Ugrađene sigurnosne provjere: Motion Photos i HDR fotografije nikad se ne rekomprimiraju, datoteke promijenjene u zadnja 24 sata nikad se ne smatraju smećem, a ništa izvan zajedničke pohrane ne može se izbrisati.
- Zakazano čišćenje djeluje samo na očito smeće starije od 24 sata i uvijek ga prvo premješta u LUSTRUM kantu, nikad izravno u brisanje.

## Kako se uspoređuje

S najpoznatijim čistačima, na temelju njihovih javnih opisa (studeni 2026.). Ćelije konkurenata temelje se na javnim opisima i mi ih nismo testirali. LUSTRUM-ova kompresija (samo JPEG) i zakazivanje (samo očito smeće) djelomični su; zreliji alati poput SD Maid SE rade više.

| | LUSTRUM | CCleaner | SD Maid SE | Files by Google | Norton Clean / Avast Cleanup |
|---|:---:|:---:|:---:|:---:|:---:|
| Bez oglasa | ✓ | ✗ | ✓ | ✓ | ✗ |
| Bez pristupa internetu i telemetrije | ✓ | ✗ | ~ | ✗ | ✗ |
| Otvoreni kod | ✓ | ✗ | ✓ | ✗ | ✗ |
| Duplikati i slične fotografije | ✓ | ~ | ✓ | ~ | ✓ |
| Ostaci deinstaliranih aplikacija | ~ | ✓ | ✓ | ✗ | ~ |
| Kompresija fotografija | ~ | ✓ | ✓ | ✗ | ~ |
| Zakazano čišćenje | ~ | ~ | ✓ | ✗ | ✓ |
| „RAM boost“ | ~ | ✓ | ✗ | ✗ | ✓ |
| Podrška za root / Shizuku | ~ | ✗ | ✓ | ✗ | ✗ |

✓ da · ~ djelomično ili plaćeno · ✗ ne · — ne nudi se, namjerno

## Što neće raditi — namjerno

- „RAM boost“ i ubojice aplikacija u pozadini. Android sam upravlja memorijom; ti gumbi ne pomažu i troše bateriju.
- Zajamčeno čišćenje predmemorije drugih aplikacija jednim dodirom. Android to zabranjuje bez posebnih ovlasti; LUSTRUM nudi sustavno potpomognuto čišćenje (rezultati se razlikuju) i poveznice na zaslon pohrane svake aplikacije.
- iOS. Sustav ne dopušta čišćenje izvan vlastitog sandboxa aplikacije.
- Agresivna automatizacija u pozadini. Zakazano čišćenje dira samo očito smeće starije od 24 sata, nikad vaše fotografije ili dokumente.
- Zaviriti u mape Android/data drugih aplikacija. Android 11+ to blokira za svaku običnu aplikaciju; mogu samo root ili Shizuku. LUSTRUM koristi root samo za čišćenje predmemorije i ne podržava Shizuku.

## Dopuštenja, jednostavnim riječima

| Dopuštenje | Zašto |
|---|---|
| Mediji | Skenira fotografije, video i audio. Pri brisanju Android traži potvrdu. |
| Pristup svim datotekama (neobvezno) | Dokumenti, smeće, ostaci, prazne mape i kompresija. |
| Pristup korištenju (neobvezno) | Veličina predmemorije po aplikaciji i kada je svaka aplikacija zadnji put korištena. |
| Uklanjanje paketa | Omogućuje vam da deinstalirate aplikaciju s popisa. |

## Preuzmite LUSTRUM

Beta — verzija 0.8.0. Instalira se izravno; račun u trgovini nije potreban.

1. Preuzmite APK iz najnovijeg izdanja.
2. Dopustite instalaciju iz ovog izvora kad Android pita.
3. Otvorite LUSTRUM, odobrite pristup medijima i dodirnite Skeniraj. Neobvezni dodatni pristup otključava dokumente, ostatke i kompresiju.

## Izgradnja

JDK 21, Android SDK, Gradle 8.14+: pokrenite `gradle assembleRelease` (`gradle testDebugUnitTest` pokreće jedinične testove). APK se pojavljuje u `app/build/outputs/apk/release/`. Tijek rada Build APK testira, gradi i objavljuje izdanje za svaku novu verziju poslanu na main. APK-ovi su potpisani stabilnim javnim ključem pohranjenim u repozitoriju (`tools/lustrum-public.jks`), pa se ažuriranja instaliraju jedno preko drugoga; za vlastitu distribuciju dodajte svoj ključ kao tajne repozitorija (`LUSTRUM_KEYSTORE_B64`, `LUSTRUM_STORE_PASS`, `LUSTRUM_KEY_PASS`, `LUSTRUM_KEY_ALIAS`).

## Status

Beta. 25 jediničnih testova, 11 instrumentiranih testova na Android emulatoru i dimni test minimizirane release verzije izvode se u CI-ju; još nije testirano na fizičkom telefonu. Prijevodi su strojni i nisu ih pregledali izvorni govornici. Verzije od 0.4.0 nadalje dijele jedan ključ za potpisivanje, pa se ažuriranja instaliraju preko stare verzije (od 0.3.0 ili ranije, deinstalirajte jednom).

---

Objavljeno pod licencijom MIT. © 2026 Alexandru-Ionuț Chiuță (Alexio)
