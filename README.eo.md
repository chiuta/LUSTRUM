[English](README.md) · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · [Deutsch](README.de.md) · [Magyar](README.hu.md) · [Українська](README.uk.md) · [Romani čhib](README.rmy.md) · [Türkçe](README.tr.md) · [Qırımtatarca](README.crh.md) · [Русский](README.ru.md) · [Српски](README.sr.md) · [Slovenčina](README.sk.md) · [Български](README.bg.md) · [Hrvatski](README.hr.md) · [Ελληνικά](README.el.md) · [ייִדיש](README.yi.md) · [Čeština](README.cs.md) · [Polski](README.pl.md) · [Հայերեն](README.hy.md) · [Русиньскый язык](README.rue.md) · [Shqip](README.sq.md) · [Македонски](README.mk.md) · **Esperanto** · [Latina](README.la.md)

# LUSTRUM

> **Reprenu vian telefonon. Nenio forlasas ĝin.**

LUSTRUM trovas rubon, duplikatojn, similajn fotojn kaj restaĵojn de aplikaĵoj — kaj purigas ilin nur kun via aprobo. Ĝi ne havas permeson INTERNET, do ĝi fizike ne povas sendi ion ajn ien ajn.

**Versio: 0.8.0 · Laste ĝisdatigita: 26 novembro 2026**

[lustrum.chiuta.ro/](https://lustrum.chiuta.ro/)

## Kion ĝi faras

- **Konserva spaco unuavide** — Uzata kaj libera spaco, dividita laŭ bildoj, videoj, sono, dokumentoj kaj arkivoj.
- **Grandaj, malnovaj kaj rubaj dosieroj** — Dosieroj pli ol 50 MB, netuŝitaj dum jaro, provizoraj dosieroj, miniaturoj, rubujo kaj interrompitaj elŝutoj.
- **Precizaj duplikatoj** — Kongruigitaj laŭ grando, poste per rapida fingrospuro, kaj fine per plena SHA-256. Implicite la plej malnova kopio restas.
- **Similaj fotoj** — Percepta haketado trovas grandeco-ŝanĝitajn, re-konservitajn kaj ripetitajn fotojn, grupigitajn sen ĉenado. Vi kontrolas ĉiun grupon; implicite la plej granda kopio restas.
- **Restaĵoj de aplikaĵoj** — Dosierujoj lasitaj de aplikaĵoj, kiujn vi delonge malinstalis, kaj ankaŭ malplenaj dosierujoj.
- **Foto-densigo** — Rekodas grandajn JPEG-ojn kaj anstataŭigas ilin nur se la rezulto estas almenaŭ 20% pli malgranda. EXIF restas; Motion Photos kaj HDR-fotoj estas preterlasataj.
- **Aplikaĵoj, kaŝmemoroj kaj neuzataj** — Grando de kaŝmemoro laŭ aplikaĵo, dato de lasta uzo, unu tuŝo al ĝiaj agordoj aŭ al malinstalo.
- **Stato de la aparato** — RAM, bateria nivelo kaj temperaturo — nur legebla, por informo.
- **Malakraj kaj malhelaj fotoj** — Mezuras akrecon kaj lumecon sur malgranda kopio de ĉiu foto kaj listigas la probablajn malsukcesaĵojn por ke vi kontrolu.
- **Sekura forigo kun malfaro** — Laŭvola LUSTRUM-rubujo: forigitaj dosieroj atendas 30 tagojn kaj povas esti restarigitaj; spaco liberiĝas kiam vi malplenigas ĝin.
- **Antaŭrigardoj kaj plej grandaj dosierujoj** — Miniaturoj en ĉiu listo, rangotabelo de la dosierujoj, kiuj formanĝas vian konservan spacon, kaj kuranta sumo de tio, kion vi liberigis.
- **Swiper** — Trairu fotojn kaj videojn unu post la alia, la plej malnovajn unue: ŝovu maldekstren por forigi, dekstren por konservi. Nenio estas forigita ĝis vi konfirmos fine.
- **Planita purigado** — Semajne aŭ monate, fone, kun bona baterio: sciigo, aŭ aŭtomata purigo de evidenta ruba nur pli ol 24 horojn aĝa. Purigitaj dosieroj ĉiam iras unue al la 30-taga LUSTRUM-rubujo.
- **Plej bona foto kaj similaj videoj** — En ĉiu grupo de similaj fotoj la plej akra kopio estas proponata unue. Similaj videoj estas kongruigataj laŭ meza kadro kaj preskaŭ sama daŭro.
- **Sistem-helpata kaŝmemor-tondado** — Petas Android-on liberigi kaŝmemorajn datumojn de aliaj aplikaĵoj per peto de konserva spaco. Rezultoj varias laŭ aparato; ne ekzistas magio ĉe root-nivelo. Sur rootitaj telefonoj ĝi ankaŭ uzas root por purigi ĉiujn kaŝmemorojn.

## Vidu ĝin en ago

Veraj ekranbildoj kaj ekranregistraĵoj de LUSTRUM funkcianta sur Android-emulilo kun generitaj ekzemplaj dosieroj — ne sur fizika telefono.

![Hejmo: konserva spaco unuavide kaj unutuŝa skanado](media/home-after.png)
![Trovitaj rubaj dosieroj, pretaj por kontrolo](media/files-junk.png)
![Identaj dosieroj, unu kopio restas po grupo](media/dupes-exact.png)
![Similaj fotoj: la plej akra kopio restas](media/dupes-similar.png)
![Swiper: ŝovu por konservi aŭ forigi, nenio estas forigita ĝis vi konfirmos](media/swiper-marked.png)
![Planita purigado, sekura forigo kaj kaŝmemor-tondado](media/schedule.png)

**Mallongaj demonstraj videoj:** [▶ Skanado de la telefono](media/scan.mp4) · [▶ Trovado de duplikatoj](media/dupes.mp4) · [▶ Swiper en ago](media/swiper.mp4) · [▶ Planado de aŭtomata purigado](media/schedule.mp4)

## Privata laŭ konstruo

Plej multaj purigiloj gajnas sian vivtenon per reklamoj kaj datumoj. LUSTRUM estas konstruita inverse.

- Neniu permeso INTERNET en la manifesto — vi povas kontroli tion en la aplikaĵa informo de via sistemo.
- Neniuj kontoj, neniu analitiko, neniuj reklamoj, neniaj aĉetaj instigoj.
- Ĉiu forigo estas unue konfirmata; forigoj de aŭdvidaĵoj trapasas la propran sisteman dialogon de Android.
- Enkonstruitaj sekurecaj kontroloj: Motion Photos kaj HDR-fotoj neniam estas re-densigataj, dosieroj ŝanĝitaj en la lastaj 24 horoj neniam estas nomataj ruboj, kaj nenio ekster la komuna konserva spaco povas esti forigita.
- Planita purigado agas nur sur evidenta ruba pli ol 24 horojn aĝa kaj ĉiam unue movas ĝin al la LUSTRUM-rubujo, neniam rekte al forigo.

## Kiel ĝi komparas

Kontraŭ la plej konataj purigiloj, surbaze de iliaj publikaj priskriboj (novembro 2026). La ĉeloj de konkurantoj venas el publikaj priskriboj kaj ne estis testitaj de ni. La densigo de LUSTRUM (nur JPEG) kaj la planado (nur evidenta ruba) estas partaj; maturaj iloj kiel SD Maid SE faras pli.

| | LUSTRUM | CCleaner | SD Maid SE | Files by Google | Norton Clean / Avast Cleanup |
|---|:---:|:---:|:---:|:---:|:---:|
| Sen reklamoj | ✓ | ✗ | ✓ | ✓ | ✗ |
| Sen interreta aliro aŭ telemezuro | ✓ | ✗ | ~ | ✗ | ✗ |
| Malfermita fontkodo | ✓ | ✗ | ✓ | ✗ | ✗ |
| Duplikatoj kaj similaj fotoj | ✓ | ~ | ✓ | ~ | ✓ |
| Restaĵoj de malinstalitaj aplikaĵoj | ~ | ✓ | ✓ | ✗ | ~ |
| Foto-densigo | ~ | ✓ | ✓ | ✗ | ~ |
| Planita purigado | ~ | ~ | ✓ | ✗ | ✓ |
| „RAM boost“ | ~ | ✓ | ✗ | ✗ | ✓ |
| Subteno de root / Shizuku | ~ | ✗ | ✓ | ✗ | ✗ |

✓ jes · ~ parte aŭ pagenda · ✗ ne · — ne ofertata, intence

## Kion ĝi ne faros — intence

- „RAM boost“ kaj mortigiloj de fonaj aplikaĵoj. Android mem administras memoron; tiuj butonoj ne helpas kaj malplenigas la baterion.
- Garantiita unutuŝa purigo de la kaŝmemoroj de aliaj aplikaĵoj. Android malpermesas ĝin sen apartaj privilegioj; LUSTRUM proponas sistem-helpatan tondadon (rezultoj varias) kaj ligilojn al la konserva ekrano de ĉiu aplikaĵo.
- iOS. La sistemo ne permesas purigadon ekster la propra sablokesto de aplikaĵo.
- Agresema fona aŭtomatigo. Planita purigado tuŝas nur evidentan rubon pli ol 24 horojn aĝan, neniam viajn fotojn aŭ dokumentojn.
- Rigardado en la dosierujojn Android/data de aliaj aplikaĵoj. Android 11+ blokas tion por ĉiu ordinara aplikaĵo; nur root aŭ Shizuku povas. LUSTRUM uzas root nur por la kaŝmemor-tondado kaj ne subtenas Shizuku.

## Permesoj, per simplaj vortoj

| Permeso | Kial |
|---|---|
| Aŭdvidaĵoj | Skanas fotojn, videojn kaj sonon. Forigo petas konfirmon de Android. |
| Aliro al ĉiuj dosieroj (laŭvola) | Dokumentoj, ruboj, restaĵoj, malplenaj dosierujoj kaj densigo. |
| Uzaliro (laŭvola) | Grando de kaŝmemoro laŭ aplikaĵo kaj kiam ĉiu aplikaĵo estis laste uzata. |
| Forigo de pakaĵoj | Lasas vin malinstali aplikaĵon el la listo. |

## Akiru LUSTRUM

Beta — versio 0.8.0. Instaliĝas rekte; nenia konto ĉe vendejo necesas.

1. Elŝutu la APK-on el la plej lasta eldono.
2. Permesu instaladon el ĉi tiu fonto kiam Android demandas.
3. Malfermu LUSTRUM, donu aliron al aŭdvidaĵoj kaj tuŝu Skani. Laŭvola ekstra aliro malŝlosas dokumentojn, restaĵojn kaj densigon.

## Konstruado

JDK 21, Android SDK, Gradle 8.14+: rulu `gradle assembleRelease` (`gradle testDebugUnitTest` rulas la unuotestojn). La APK aperas en `app/build/outputs/apk/release/`. La laborfluo Build APK testas, konstruas kaj eldonas version por ĉiu nova versio puŝita al main. APK-oj estas subskribitaj per stabila publika ŝlosilo konservata en la deponejo (`tools/lustrum-public.jks`), tiel ke ĝisdatigoj instaliĝas unu sur la alia; por via propra distribuo aldonu vian ŝlosilon kiel deponejajn sekretojn (`LUSTRUM_KEYSTORE_B64`, `LUSTRUM_STORE_PASS`, `LUSTRUM_KEY_PASS`, `LUSTRUM_KEY_ALIAS`).

## Stato

Beta. En CI rulas 25 unuotestoj, 11 instrumentitaj testoj sur Android-emulilo kaj fumtesto de la minimumigita release-konstruo; ankoraŭ netestita sur fizika telefono. Tradukoj estas maŝinaj kaj ne kontrolitaj de denaskaj parolantoj. Konstruoj ekde 0.4.0 komunhavas unu subskriban ŝlosilon, do ĝisdatigoj instaliĝas sur la malnova versio (de 0.3.0 aŭ pli frue, malinstalu unufoje).

---

Eldonita laŭ la licenco MIT. © 2026 Alexandru-Ionuț Chiuță (Alexio)
