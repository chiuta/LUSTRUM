[English](README.md) · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · [Deutsch](README.de.md) · [Magyar](README.hu.md) · [Українська](README.uk.md) · [Romani čhib](README.rmy.md) · [Türkçe](README.tr.md) · [Qırımtatarca](README.crh.md) · [Русский](README.ru.md) · [Српски](README.sr.md) · [Slovenčina](README.sk.md) · [Български](README.bg.md) · [Hrvatski](README.hr.md) · [Ελληνικά](README.el.md) · [ייִדיש](README.yi.md) · **Čeština** · [Polski](README.pl.md) · [Հայերեն](README.hy.md) · [Русиньскый язык](README.rue.md) · [Shqip](README.sq.md) · [Македонски](README.mk.md) · [Esperanto](README.eo.md) · [Latina](README.la.md)

# LUSTRUM

> **Získejte svůj telefon zpět. Nic z něj neodchází.**

LUSTRUM najde odpad, duplicity, podobné fotografie a zbytky aplikací — a vyčistí je jen s vaším souhlasem. Nemá oprávnění INTERNET, takže fyzicky nemůže nikam nic odeslat.

**Verze: 0.8.0 · Poslední aktualizace: 26. listopadu 2026**

[lustrum.chiuta.ro/](https://lustrum.chiuta.ro/)

## Co umí

- **Úložiště na první pohled** — Využité a volné místo rozdělené na obrázky, video, zvuk, dokumenty a archivy.
- **Velké, staré a nepotřebné soubory** — Soubory nad 50 MB, rok nedotčené, dočasné soubory, miniatury, koš a přerušená stahování.
- **Přesné duplicity** — Porovnání podle velikosti, pak rychlého otisku a nakonec úplného SHA-256. Ve výchozím nastavení se ponechá nejstarší kopie.
- **Podobné fotografie** — Percepční hashování najde zmenšené, znovu uložené a opakované snímky, seskupené bez řetězení. Každou skupinu zkontrolujete vy; ve výchozím nastavení se ponechá největší kopie.
- **Zbytky aplikací** — Složky, které po sobě nechaly dávno odinstalované aplikace, a prázdné složky.
- **Komprese fotografií** — Překóduje velké soubory JPEG a nahradí je, jen pokud je výsledek alespoň o 20 % menší. EXIF se zachovává; Motion Photos a snímky HDR se přeskakují.
- **Aplikace, mezipaměti a nepoužívané** — Velikost mezipaměti podle aplikace, datum posledního použití, jedno klepnutí k jejímu nastavení nebo k odinstalaci.
- **Stav zařízení** — RAM, úroveň a teplota baterie — pouze pro čtení, informativně.
- **Rozmazané a tmavé fotografie** — Měří ostrost a jas na malé kopii každé fotografie a vypíše pravděpodobné nepovedené snímky ke kontrole.
- **Bezpečné mazání s vrácením** — Volitelný koš LUSTRUM: smazané soubory čekají 30 dní a lze je obnovit; místo se uvolní, když koš vyprázdníte.
- **Náhledy a největší složky** — Miniatury v každém seznamu, žebříček složek, které zabírají nejvíc úložiště, a průběžný součet uvolněného místa.
- **Swiper** — Procházejte fotografie a videa jedno po druhém, od nejstarších: přejetím doleva smažete, doprava ponecháte. Nic se neodstraní, dokud na konci nepotvrdíte.
- **Plánované čištění** — Týdně nebo měsíčně, na pozadí, při dobré baterii: oznámení, nebo automatické vyčištění jen zjevného odpadu staršího než 24 hodin. Vyčištěné soubory vždy nejprve putují do 30denního koše LUSTRUM.
- **Nejlepší fotografie a podobná videa** — V každé skupině podobných fotografií se jako první navrhne nejostřejší kopie. Podobná videa se porovnávají podle prostředního snímku a téměř shodné délky.
- **Čištění mezipaměti s pomocí systému** — Požádá Android o uvolnění dat v mezipaměti jiných aplikací prostřednictvím požadavku na úložiště. Výsledky se liší podle zařízení; žádná kouzla na úrovni root. Na telefonech s rootem používá root také k vyčištění všech mezipamětí.

## Podívejte se, jak funguje

Skutečné snímky obrazovky a nahrávky obrazovky LUSTRUM běžícího v emulátoru Androidu s vygenerovanými ukázkovými soubory — ne na fyzickém telefonu.

![Domů: úložiště na první pohled a skenování jedním klepnutím](media/home-after.png)
![Nalezené nepotřebné soubory připravené ke kontrole](media/files-junk.png)
![Shodné soubory, v každé skupině zůstává jedna kopie](media/dupes-exact.png)
![Podobné fotografie: ponechá se nejostřejší kopie](media/dupes-similar.png)
![Swiper: přejetím ponecháte nebo smažete, nic se neodstraní, dokud nepotvrdíte](media/swiper-marked.png)
![Plánované čištění, bezpečné mazání a čištění mezipaměti](media/schedule.png)

**Krátká demo videa:** [▶ Skenování telefonu](media/scan.mp4) · [▶ Hledání duplicit](media/dupes.mp4) · [▶ Swiper v akci](media/swiper.mp4) · [▶ Plánování automatického čištění](media/schedule.mp4)

## Soukromé už konstrukcí

Většina čističů se živí reklamou a daty. LUSTRUM je postaven opačně.

- Žádné oprávnění INTERNET v manifestu — můžete si to ověřit v informacích o aplikaci ve vašem systému.
- Žádné účty, žádná analytika, žádné reklamy, žádné výzvy k nákupu.
- Každé smazání se nejdřív potvrzuje; mazání médií prochází vlastním systémovým dialogem Androidu.
- Vestavěné bezpečnostní kontroly: Motion Photos a fotografie HDR se nikdy znovu nekomprimují, soubory změněné za posledních 24 hodin se nikdy neoznačí za odpad a nic mimo sdílené úložiště nelze smazat.
- Plánované čištění zasahuje jen do zjevného odpadu staršího než 24 hodin a vždy jej nejprve přesune do koše LUSTRUM, nikdy rovnou ke smazání.

## Jak si stojí v porovnání

Proti nejznámějším čističům, na základě jejich veřejných popisů (listopad 2026). Buňky konkurence vycházejí z veřejných popisů a sami jsme je netestovali. Komprese LUSTRUM (jen JPEG) a plánování (jen zjevný odpad) jsou částečné; vyspělé nástroje jako SD Maid SE umějí víc.

| | LUSTRUM | CCleaner | SD Maid SE | Files by Google | Norton Clean / Avast Cleanup |
|---|:---:|:---:|:---:|:---:|:---:|
| Bez reklam | ✓ | ✗ | ✓ | ✓ | ✗ |
| Bez přístupu k internetu a telemetrie | ✓ | ✗ | ~ | ✗ | ✗ |
| Otevřený zdrojový kód | ✓ | ✗ | ✓ | ✗ | ✗ |
| Duplicity a podobné fotografie | ✓ | ~ | ✓ | ~ | ✓ |
| Zbytky odinstalovaných aplikací | ~ | ✓ | ✓ | ✗ | ~ |
| Komprese fotografií | ~ | ✓ | ✓ | ✗ | ~ |
| Plánované čištění | ~ | ~ | ✓ | ✗ | ✓ |
| „RAM boost“ | ~ | ✓ | ✗ | ✗ | ✓ |
| Podpora root / Shizuku | ~ | ✗ | ✓ | ✗ | ✗ |

✓ ano · ~ částečně nebo placeně · ✗ ne · — nenabízí se, záměrně

## Co neudělá — záměrně

- „RAM boost“ a zabíječe aplikací na pozadí. Android spravuje paměť sám; tato tlačítka nepomáhají a vybíjejí baterii.
- Zaručené vyčištění mezipaměti jiných aplikací jedním klepnutím. Android to bez zvláštních oprávnění zakazuje; LUSTRUM nabízí čištění s pomocí systému (výsledky se liší) a odkazy na obrazovku úložiště každé aplikace.
- iOS. Systém nedovoluje čištění mimo vlastní sandbox aplikace.
- Agresivní automatizaci na pozadí. Plánované čištění se dotkne jen zjevného odpadu staršího než 24 hodin, nikdy vašich fotografií ani dokumentů.
- Nahlížení do složek Android/data jiných aplikací. Android 11+ to blokuje každé běžné aplikaci; může jen root nebo Shizuku. LUSTRUM používá root jen k čištění mezipaměti a Shizuku nepodporuje.

## Oprávnění jednoduše

| Oprávnění | Proč |
|---|---|
| Média | Skenuje fotografie, video a zvuk. Při mazání Android žádá o potvrzení. |
| Přístup ke všem souborům (volitelné) | Dokumenty, odpad, zbytky, prázdné složky a komprese. |
| Přístup k využití (volitelné) | Velikost mezipaměti podle aplikace a kdy byla která aplikace naposledy použita. |
| Odebrání balíčků | Umožňuje odinstalovat aplikaci ze seznamu. |

## Získejte LUSTRUM

Beta — verze 0.8.0. Instaluje se přímo; účet v obchodě není potřeba.

1. Stáhněte APK z nejnovějšího vydání.
2. Když se Android zeptá, povolte instalaci z tohoto zdroje.
3. Otevřete LUSTRUM, udělte přístup k médiím a klepněte na Skenovat. Volitelný další přístup odemkne dokumenty, zbytky a kompresi.

## Sestavení

JDK 21, Android SDK, Gradle 8.14+: spusťte `gradle assembleRelease` (`gradle testDebugUnitTest` spustí jednotkové testy). APK se objeví v `app/build/outputs/apk/release/`. Pracovní postup Build APK otestuje, sestaví a vydá release pro každou novou verzi odeslanou do main. APK jsou podepsána stabilním veřejným klíčem uloženým v repozitáři (`tools/lustrum-public.jks`), takže se aktualizace instalují přes sebe; pro vlastní distribuci přidejte svůj klíč jako tajné údaje repozitáře (`LUSTRUM_KEYSTORE_B64`, `LUSTRUM_STORE_PASS`, `LUSTRUM_KEY_PASS`, `LUSTRUM_KEY_ALIAS`).

## Stav

Beta. V CI běží 25 jednotkových testů, 11 instrumentovaných testů v emulátoru Androidu a smoke test minifikovaného release sestavení; zatím netestováno na fyzickém telefonu. Překlady jsou strojové a nekontrolovali je rodilí mluvčí. Verze od 0.4.0 sdílejí jeden podpisový klíč, takže se aktualizace instalují přes starou verzi (od 0.3.0 nebo starší jednou odinstalujte).

---

Vydáno pod licencí MIT. © 2026 Alexandru-Ionuț Chiuță (Alexio)
