[English](README.md) · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · [Deutsch](README.de.md) · [Magyar](README.hu.md) · [Українська](README.uk.md) · [Romani čhib](README.rmy.md) · [Türkçe](README.tr.md) · [Qırımtatarca](README.crh.md) · [Русский](README.ru.md) · [Српски](README.sr.md) · [Slovenčina](README.sk.md) · [Български](README.bg.md) · [Hrvatski](README.hr.md) · [Ελληνικά](README.el.md) · [ייִדיש](README.yi.md) · [Čeština](README.cs.md) · [Polski](README.pl.md) · [Հայերեն](README.hy.md) · [Русиньскый язык](README.rue.md) · **Shqip** · [Македонски](README.mk.md) · [Esperanto](README.eo.md) · [Latina](README.la.md)

# LUSTRUM

> **Merrni përsëri telefonin tuaj. Asgjë nuk del prej tij.**

LUSTRUM gjen mbeturina, dublikatë, fotografi të ngjashme dhe mbetje aplikacionesh — dhe i pastron vetëm me miratimin tuaj. Nuk ka leje INTERNET, prandaj fizikisht nuk mund të dërgojë asgjë askund.

**Versioni: 0.8.0 · Përditësimi i fundit: 26 nëntor 2026**

[lustrum.chiuta.ro/](https://lustrum.chiuta.ro/)

## Çfarë bën

- **Hapësira ruajtëse me një shikim** — Hapësira e përdorur dhe e lirë, e ndarë sipas imazheve, videove, audios, dokumenteve dhe arkivave.
- **Skedarë të mëdhenj, të vjetër dhe mbeturina** — Skedarë mbi 50 MB, të paprekur për një vit, skedarë të përkohshëm, miniatura, koshi dhe shkarkime të ndërprera.
- **Dublikatë të sakta** — Përputhen sipas madhësisë, pastaj me një shenjë gishti të shpejtë, dhe në fund me SHA-256 të plotë. Si parazgjedhje mbahet kopja më e vjetër.
- **Fotografi të ngjashme** — Hashimi perceptues gjen kuadro të përmasuara, të ruajtura sërish dhe të përsëritura, të grupuara pa zinxhirim. Ju shqyrtoni çdo grup; si parazgjedhje mbahet kopja më e madhe.
- **Mbetje aplikacionesh** — Dosje të lëna pas nga aplikacione që keni çinstaluar kohë më parë, plus dosje bosh.
- **Ngjeshja e fotografive** — Rikodon JPEG të mëdha dhe i zëvendëson vetëm nëse rezultati është të paktën 20% më i vogël. EXIF ruhet; Motion Photos dhe fotot HDR anashkalohen.
- **Aplikacione, cache dhe të papërdorura** — Madhësia e cache-it për aplikacion, data e përdorimit të fundit, një prekje te cilësimet e tij ose te çinstalimi.
- **Gjendja e pajisjes** — RAM, niveli dhe temperatura e baterisë — vetëm për lexim, për informim.
- **Fotografi të turbullta dhe të errëta** — Mat qartësinë dhe ndriçimin në një kopje të vogël të çdo fotografie dhe liston ato që ka gjasa të jenë të dështuara, që t'i shqyrtoni.
- **Fshirje e sigurt me kthim mbrapa** — Kosh opsional i LUSTRUM: skedarët e fshirë presin 30 ditë dhe mund të rikthehen; hapësira lirohet kur e zbrazni koshin.
- **Pamje paraprake dhe dosjet më të mëdha** — Miniatura në çdo listë, një renditje e dosjeve që ju hanë hapësirën, dhe një total rrjedhës i asaj që keni liruar.
- **Swiper** — Kaloni nëpër fotografi dhe video një nga një, më të vjetrat së pari: rrëshqitni majtas për të fshirë, djathtas për të mbajtur. Asgjë nuk hiqet derisa të konfirmoni në fund.
- **Pastrim i planifikuar** — Çdo javë ose çdo muaj, në sfond, me bateri të mirë: një njoftim, ose pastrim automatik vetëm i mbeturinave të dukshme më të vjetra se 24 orë. Skedarët e pastruar shkojnë gjithmonë së pari në koshin 30-ditor të LUSTRUM.
- **Fotografia më e mirë dhe video të ngjashme** — Në çdo grup fotografish të ngjashme, kopja më e qartë sugjerohet e para. Videot e ngjashme përputhen sipas një kuadri të mesëm dhe kohëzgjatjes pothuajse të njëjtë.
- **Prerje e cache-it e ndihmuar nga sistemi** — I kërkon Android-it të lirojë të dhënat e ruajtura në cache të aplikacioneve të tjera duke kërkuar hapësirë ruajtëse. Rezultatet ndryshojnë sipas pajisjes; nuk ka magji në nivel root. Në telefonat me root përdor gjithashtu root-in për të pastruar të gjitha cache-t.

## Shihe në veprim

Pamje ekrani dhe regjistrime ekrani reale të LUSTRUM që punon në një emulator Android me skedarë shembull të gjeneruar — jo në një telefon fizik.

![Ballina: hapësira ruajtëse me një shikim dhe skanim me një prekje](media/home-after.png)
![Skedarë mbeturinë të gjetur, gati për shqyrtim](media/files-junk.png)
![Skedarë identikë, një kopje mbahet për grup](media/dupes-exact.png)
![Fotografi të ngjashme: mbahet kopja më e qartë](media/dupes-similar.png)
![Swiper: rrëshqit për të mbajtur ose fshirë, asgjë nuk hiqet derisa të konfirmosh](media/swiper-marked.png)
![Pastrim i planifikuar, fshirje e sigurt dhe prerje e cache-it](media/schedule.png)

**Video të shkurtra demonstrimi:** [▶ Skanimi i telefonit](media/scan.mp4) · [▶ Gjetja e dublikatave](media/dupes.mp4) · [▶ Swiper në veprim](media/swiper.mp4) · [▶ Planifikimi i pastrimit automatik](media/schedule.mp4)

## Privat nga konstruksioni

Shumica e pastruesve nxjerrin të ardhura nga reklamat dhe të dhënat. LUSTRUM është ndërtuar anasjelltas.

- Asnjë leje INTERNET në manifest — mund ta verifikoni te informacioni i aplikacionit në sistemin tuaj.
- Pa llogari, pa analitikë, pa reklama, pa nxitje për blerje.
- Çdo fshirje konfirmohet së pari; fshirjet e medias kalojnë përmes dialogut të vetë sistemit të Android.
- Kontrolle sigurie të integruara: Motion Photos dhe fotot HDR nuk rikompresohen kurrë, skedarët e ndryshuar në 24 orët e fundit nuk quhen kurrë mbeturina, dhe asgjë jashtë hapësirës ruajtëse të përbashkët nuk mund të fshihet.
- Pastrimi i planifikuar vepron vetëm mbi mbeturinat e dukshme më të vjetra se 24 orë dhe i zhvendos gjithmonë së pari në koshin e LUSTRUM, kurrë drejtpërdrejt në fshirje.

## Si krahasohet

Me pastruesit më të njohur, bazuar në përshkrimet e tyre publike (nëntor 2026). Qelizat e konkurrentëve vijnë nga përshkrime publike dhe nuk janë testuar nga ne. Ngjeshja e LUSTRUM (vetëm JPEG) dhe planifikimi (vetëm mbeturinat e dukshme) janë të pjesshme; mjete të pjekura si SD Maid SE bëjnë më shumë.

| | LUSTRUM | CCleaner | SD Maid SE | Files by Google | Norton Clean / Avast Cleanup |
|---|:---:|:---:|:---:|:---:|:---:|
| Pa reklama | ✓ | ✗ | ✓ | ✓ | ✗ |
| Pa qasje në internet ose telemetri | ✓ | ✗ | ~ | ✗ | ✗ |
| Burim i hapur | ✓ | ✗ | ✓ | ✗ | ✗ |
| Dublikatë dhe fotografi të ngjashme | ✓ | ~ | ✓ | ~ | ✓ |
| Mbetje të aplikacioneve të çinstaluara | ~ | ✓ | ✓ | ✗ | ~ |
| Ngjeshja e fotografive | ~ | ✓ | ✓ | ✗ | ~ |
| Pastrim i planifikuar | ~ | ~ | ✓ | ✗ | ✓ |
| „RAM boost“ | ~ | ✓ | ✗ | ✗ | ✓ |
| Mbështetje për root / Shizuku | ~ | ✗ | ✓ | ✗ | ✗ |

✓ po · ~ pjesërisht ose me pagesë · ✗ jo · — nuk ofrohet, me qëllim

## Çfarë nuk do të bëjë — me qëllim

- „RAM boost“ dhe vrasës aplikacionesh në sfond. Android e menaxhon vetë memorien; këto butona nuk ndihmojnë dhe e shkarkojnë baterinë.
- Pastrim i garantuar me një prekje i cache-it të aplikacioneve të tjera. Android e ndalon pa privilegje të veçanta; LUSTRUM ofron një prerje të ndihmuar nga sistemi (rezultatet ndryshojnë) dhe lidhje me ekranin e hapësirës ruajtëse të çdo aplikacioni.
- iOS. Sistemi nuk lejon pastrim jashtë sandbox-it të vetë aplikacionit.
- Automatizim agresiv në sfond. Pastrimi i planifikuar prek vetëm mbeturinat e dukshme më të vjetra se 24 orë, kurrë fotografitë ose dokumentet tuaja.
- Të shikojë brenda dosjeve Android/data të aplikacioneve të tjera. Android 11+ e bllokon këtë për çdo aplikacion normal; vetëm root ose Shizuku mundet. LUSTRUM përdor root vetëm për prerjen e cache-it dhe nuk mbështet Shizuku.

## Lejet, me fjalë të thjeshta

| Leja | Pse |
|---|---|
| Media | Skanon fotografi, video dhe audio. Fshirja kërkon konfirmim nga Android. |
| Qasje në të gjithë skedarët (opsionale) | Dokumente, mbeturina, mbetje, dosje bosh dhe ngjeshje. |
| Qasje në përdorim (opsionale) | Madhësia e cache-it për aplikacion dhe kur është përdorur çdo aplikacion për herë të fundit. |
| Heqja e paketave | Ju lejon të çinstaloni një aplikacion nga lista. |

## Merrni LUSTRUM

Beta — versioni 0.8.0. Instalohet drejtpërdrejt; nuk nevojitet llogari në dyqan.

1. Shkarkoni APK-në nga botimi i fundit.
2. Lejoni instalimin nga ky burim kur Android ju pyet.
3. Hapni LUSTRUM, jepni qasje në media dhe prekni Skano. Qasja shtesë opsionale hap dokumentet, mbetjet dhe ngjeshjen.

## Ndërtimi

JDK 21, Android SDK, Gradle 8.14+: ekzekutoni `gradle assembleRelease` (`gradle testDebugUnitTest` ekzekuton testet njësi). APK shfaqet te `app/build/outputs/apk/release/`. Rrjedha e punës Build APK teston, ndërton dhe publikon një botim për çdo version të ri të shtyrë në main. APK-të nënshkruhen me një çelës publik të qëndrueshëm të ruajtur në depo (`tools/lustrum-public.jks`), kështu që përditësimet instalohen mbi njëra-tjetrën; për shpërndarjen tuaj shtoni çelësin tuaj si sekrete të depos (`LUSTRUM_KEYSTORE_B64`, `LUSTRUM_STORE_PASS`, `LUSTRUM_KEY_PASS`, `LUSTRUM_KEY_ALIAS`).

## Statusi

Beta. 25 teste njësi, 11 teste të instrumentuara në një emulator Android dhe një test tymi i ndërtimit release të minimizuar ekzekutohen në CI; ende të patestuar në një telefon fizik. Përkthimet janë të bëra me makinë dhe nuk janë shqyrtuar nga folës amtarë. Ndërtimet nga 0.4.0 e tutje ndajnë një çelës nënshkrimi, kështu që përditësimet instalohen mbi versionin e vjetër (nga 0.3.0 ose më herët, çinstalojeni një herë).

---

Botuar nën licencën MIT. © 2026 Alexandru-Ionuț Chiuță (Alexio)
