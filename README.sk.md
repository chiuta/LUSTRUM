[English](README.md) · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · [Deutsch](README.de.md) · [Magyar](README.hu.md) · [Українська](README.uk.md) · [Romani čhib](README.rmy.md) · [Türkçe](README.tr.md) · [Qırımtatarca](README.crh.md) · [Русский](README.ru.md) · [Српски](README.sr.md) · **Slovenčina** · [Български](README.bg.md) · [Hrvatski](README.hr.md) · [Ελληνικά](README.el.md) · [ייִדיש](README.yi.md) · [Čeština](README.cs.md) · [Polski](README.pl.md) · [Հայերեն](README.hy.md) · [Русиньскый язык](README.rue.md) · [Shqip](README.sq.md) · [Македонски](README.mk.md) · [Esperanto](README.eo.md) · [Latina](README.la.md)

# LUSTRUM

> **Získajte svoj telefón späť. Nič ho neopúšťa.**

LUSTRUM nájde odpad, duplikáty, podobné fotografie a zvyšky po aplikáciách — a vyčistí ich iba s vaším súhlasom. Nemá povolenie INTERNET, takže fyzicky nemôže nikam nič odoslať.

**Verzia: 0.8.0 · Posledná aktualizácia: 26. november 2026**

[lustrum.chiuta.ro/](https://lustrum.chiuta.ro/)

## Čo robí

- **Úložisko na prvý pohľad** — Využité a voľné miesto rozdelené na obrázky, video, zvuk, dokumenty a archívy.
- **Veľké, staré a nepotrebné súbory** — Súbory nad 50 MB, nedotknuté rok, dočasné súbory, miniatúry, kôš a prerušené preberania.
- **Presné duplikáty** — Porovnávajú sa podľa veľkosti, potom podľa rýchleho odtlačku, potom podľa úplného SHA-256. Štandardne sa ponechá najstaršia kópia.
- **Podobné fotografie** — Percepčné hašovanie nájde fotografie so zmenenou veľkosťou, znovu uložené a opakované zábery, zoskupené bez reťazenia. Každú skupinu si prezriete vy; štandardne sa ponechá najväčšia kópia.
- **Zvyšky po aplikáciách** — Priečinky zostavšie po aplikáciách, ktoré ste odinštalovali dávno, a prázdne priečinky.
- **Kompresia fotografií** — Znovu zakóduje veľké JPEG súbory a nahradí ich, iba ak je výsledok aspoň o 20 % menší. EXIF sa zachová; Motion Photo a HDR snímky sa preskakujú.
- **Aplikácie, vyrovnávacie pamäte a nepoužívané** — Veľkosť vyrovnávacej pamäte pre každú aplikáciu, dátum posledného použitia, jedno ťuknutie na jej nastavenia alebo odinštalovanie.
- **Stav zariadenia** — RAM, úroveň a teplota batérie — iba na čítanie, pre informáciu.
- **Rozmazané a tmavé fotografie** — Meria ostrosť a jas na malej kópii každej fotografie a uvedie pravdepodobné nepodarky na vaše posúdenie.
- **Bezpečné odstránenie so vrátením späť** — Voliteľný kôš LUSTRUM: odstránené súbory čakajú 30 dní a dajú sa obnoviť; miesto sa uvoľní, keď kôš vyprázdnite.
- **Ukážky a najväčšie priečinky** — Miniatúry v každom zozname, rebríček priečinkov, ktoré zaberajú vaše úložisko, a priebežný súčet uvoľneného miesta.
- **Swiper** — Prechádzajte fotografie a videá jedno po druhom, od najstaršieho: potiahnutím doľava odstránite, doprava ponecháte. Nič sa neodstráni, kým na konci nepotvrdíte.
- **Plánované čistenie** — Týždenne alebo mesačne, na pozadí, pri dobrom stave batérie: oznámenie alebo automatické vyčistenie len zjavného odpadu staršieho ako 24 hodín. Vyčistené súbory vždy najprv putujú do 30-dňového koša LUSTRUM.
- **Najlepšia fotografia a podobné videá** — V každej skupine podobných fotografií sa ako prvá navrhne najostrejšia kópia. Podobné videá sa párujú podľa stredného záberu a takmer rovnakej dĺžky.
- **Čistenie vyrovnávacej pamäte s pomocou systému** — Požiada Android, aby uvoľnil dáta vo vyrovnávacej pamäti iných aplikácií vyžiadaním úložiska. Výsledky sa líšia podľa zariadenia; žiadna mágia na úrovni root neexistuje. Na telefónoch s root prístupom používa root aj na vyčistenie všetkých vyrovnávacích pamätí.

## Pozrite si ho v akcii

Skutočné snímky obrazovky a nahrávky obrazovky LUSTRUM spusteného na emulátore Androidu s vygenerovanými vzorovými súbormi — nie na fyzickom telefóne.

![Domov: úložisko na prvý pohľad a skenovanie jedným ťuknutím](media/home-after.png)
![Nájdené nepotrebné súbory, pripravené na kontrolu](media/files-junk.png)
![Rovnaké súbory, z každej skupiny sa ponechá jedna kópia](media/dupes-exact.png)
![Podobné fotografie: ponechá sa najostrejšia kópia](media/dupes-similar.png)
![Swiper: potiahnutím ponechajte alebo odstráňte, nič sa neodstráni, kým nepotvrdíte](media/swiper-marked.png)
![Plánované čistenie, bezpečné odstránenie a čistenie vyrovnávacej pamäte](media/schedule.png)

**Krátke ukážkové videá:** [▶ Skenovanie telefónu](media/scan.mp4) · [▶ Hľadanie duplikátov](media/dupes.mp4) · [▶ Swiper v akcii](media/swiper.mp4) · [▶ Plánovanie automatického čistenia](media/schedule.mp4)

## Súkromné už z podstaty

Väčšina čistiacich nástrojov zarába na reklamách a dátach. LUSTRUM je postavený opačne.

- V manifeste nie je povolenie INTERNET — môžete si to overiť v informáciách o aplikácii vo vašom systéme.
- Žiadne účty, žiadna analytika, žiadne reklamy, žiadne výzvy na nákup.
- Každé odstránenie sa najprv potvrdzuje; odstránenie médií prechádza cez vlastný systémový dialóg Androidu.
- Vstavané bezpečnostné kontroly: Motion Photo a HDR fotografie sa nikdy znovu nekomprimujú, súbory zmenené za posledných 24 hodín sa nikdy nepovažujú za odpad a nič mimo zdieľaného úložiska sa nedá odstrániť.
- Plánované čistenie pôsobí len na zjavný odpad starší ako 24 hodín a vždy ho najprv presunie do koša LUSTRUM, nikdy rovno na odstránenie.

## Porovnanie

S najznámejšími čistiacimi nástrojmi, na základe ich verejných popisov (november 2026). Bunky konkurencie pochádzajú z verejných popisov a netestovali sme ich. Kompresia v LUSTRUM (iba JPEG) a plánovanie (iba zjavný odpad) sú čiastočné; vyspelé nástroje ako SD Maid SE toho robia viac.

| | LUSTRUM | CCleaner | SD Maid SE | Files by Google | Norton Clean / Avast Cleanup |
|---|:---:|:---:|:---:|:---:|:---:|
| Bez reklám | ✓ | ✗ | ✓ | ✓ | ✗ |
| Bez prístupu na internet a telemetrie | ✓ | ✗ | ~ | ✗ | ✗ |
| Open source | ✓ | ✗ | ✓ | ✗ | ✗ |
| Duplikáty a podobné fotografie | ✓ | ~ | ✓ | ~ | ✓ |
| Zvyšky po odinštalovaných aplikáciách | ~ | ✓ | ✓ | ✗ | ~ |
| Kompresia fotografií | ~ | ✓ | ✓ | ✗ | ~ |
| Plánované čistenie | ~ | ~ | ✓ | ✗ | ✓ |
| „Zrýchlenie RAM“ | ~ | ✓ | ✗ | ✗ | ✓ |
| Podpora root / Shizuku | ~ | ✗ | ✓ | ✗ | ✗ |

✓ áno · ~ čiastočne alebo platene · ✗ nie · — neponúka sa, zámerne

## Čo nebude robiť — zámerne

- „Zrýchlenie RAM“ a ukončovače aplikácií na pozadí. Android spravuje pamäť sám; tieto tlačidlá nepomáhajú a vybíjajú batériu.
- Zaručené vyčistenie vyrovnávacej pamäte iných aplikácií jedným ťuknutím. Android to bez zvláštnych oprávnení zakazuje; LUSTRUM ponúka čistenie s pomocou systému (výsledky sa líšia) a odkazuje na obrazovku úložiska každej aplikácie.
- iOS. Systém nedovoľuje čistenie mimo vlastného izolovaného priestoru aplikácie.
- Agresívnu automatizáciu na pozadí. Plánované čistenie sa dotkne iba zjavného odpadu staršieho ako 24 hodín, nikdy vašich fotografií ani dokumentov.
- Nahliadanie do priečinkov Android/data iných aplikácií. Android 11+ to blokuje každej bežnej aplikácii; môže len root alebo Shizuku. LUSTRUM používa root iba na čistenie vyrovnávacej pamäte a Shizuku nepodporuje.

## Oprávnenia jednoducho povedané

| Oprávnenie | Prečo |
|---|---|
| Médiá | Skenuje fotografie, video a zvuk. Pri odstraňovaní Android žiada o potvrdenie. |
| Prístup ku všetkým súborom (voliteľné) | Dokumenty, odpad, zvyšky, prázdne priečinky a kompresia. |
| Prístup k využitiu (voliteľné) | Veľkosť vyrovnávacej pamäte pre každú aplikáciu a kedy bola každá aplikácia naposledy použitá. |
| Odstránenie balíkov | Umožňuje odinštalovať aplikáciu zo zoznamu. |

## Získajte LUSTRUM

Beta — verzia 0.8.0. Inštaluje sa priamo; účet v obchode nie je potrebný.

1. Stiahnite APK z najnovšieho vydania.
2. Keď sa Android opýta, povoľte inštaláciu z tohto zdroja.
3. Otvorte LUSTRUM, udeľte prístup k médiám a ťuknite na Skenovať. Voliteľný dodatočný prístup odomkne dokumenty, zvyšky a kompresiu.

## Zostavenie

JDK 21, Android SDK, Gradle 8.14+: spustite `gradle assembleRelease` (`gradle testDebugUnitTest` spustí jednotkové testy). APK sa objaví v `app/build/outputs/apk/release/`. Pracovný postup Build APK otestuje, zostaví a publikuje vydanie pre každú novú verziu odoslanú do main. APK sú podpísané stabilným verejným kľúčom uloženým v repozitári (`tools/lustrum-public.jks`), takže sa aktualizácie inštalujú jedna cez druhú; pre vlastnú distribúciu pridajte svoj kľúč ako tajomstvá repozitára (`LUSTRUM_KEYSTORE_B64`, `LUSTRUM_STORE_PASS`, `LUSTRUM_KEY_PASS`, `LUSTRUM_KEY_ALIAS`).

## Stav

Beta. 25 jednotkových testov, 11 inštrumentovaných testov na emulátore Androidu a dymový test minifikovanej vydavateľskej zostavy sa spúšťajú v CI; zatiaľ netestované na fyzickom telefóne. Preklady sú strojové a neskontrolovali ich rodení hovoriaci. Zostavy od 0.4.0 zdieľajú jeden podpisový kľúč, takže sa aktualizácie inštalujú cez starú verziu (z 0.3.0 alebo staršej raz odinštalujte).

---

Vydané pod licenciou MIT. © 2026 Alexandru-Ionuț Chiuță (Alexio)
