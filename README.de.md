[English](README.md) · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · **Deutsch** · [Magyar](README.hu.md)

# LUSTRUM

> **Holen Sie sich Ihr Handy zurück. Nichts verlässt es.**

LUSTRUM findet Datenmüll, Duplikate, ähnliche Fotos und App-Reste und löscht sie nur mit Ihrer Zustimmung. Es hat keine INTERNET-Berechtigung und kann daher nichts irgendwohin senden.

**Version: 0.9.1 · Zuletzt aktualisiert: 2026-12-11**

[lustrum.chiuta.ro/](https://lustrum.chiuta.ro/)

## Was es kann

- **Speicher auf einen Blick** — Belegter und freier Platz, aufgeteilt in Bilder, Videos, Audio, Dokumente und Archive.
- **Große, alte und überflüssige Dateien** — Dateien über 50 MB, seit einem Jahr unberührt, temporäre Dateien, Vorschaubilder, Papierkorb und abgebrochene Downloads.
- **Exakte Duplikate** — Verglichen nach Größe, dann schnellem Fingerabdruck, dann vollständigem SHA-256. Standardmäßig bleibt die älteste Kopie.
- **Ähnliche Fotos** — Wahrnehmungs-Hashing findet verkleinerte, neu gespeicherte und wiederholte Aufnahmen, ohne Kettenbildung gruppiert. Sie prüfen jede Gruppe; standardmäßig bleibt die größte Kopie erhalten.
- **App-Reste** — Ordner, die längst deinstallierte Apps hinterlassen haben, sowie leere Ordner.
- **Foto-Komprimierung** — Kodiert große JPEGs neu und ersetzt sie nur, wenn das Ergebnis mindestens 20 % kleiner ist. EXIF bleibt erhalten; Motion Photos und HDR-Aufnahmen werden übersprungen.
- **Apps, Caches und Ungenutztes** — Cache-Größe pro App, Datum der letzten Nutzung, direkt zu den Einstellungen oder zur Deinstallation.
- **Gerätestatus** — RAM, Akkustand und Temperatur — nur lesend, zur Information.
- **Unscharfe & dunkle Fotos** — Misst Schärfe und Helligkeit an einer kleinen Kopie jedes Fotos und listet wahrscheinlichen Ausschuss zur Prüfung auf.
- **Sicheres Löschen mit Rückgängig** — Optionaler LUSTRUM-Papierkorb: Gelöschtes wartet 30 Tage und lässt sich wiederherstellen; Speicher wird beim Leeren frei.
- **Vorschauen & größte Ordner** — Vorschaubilder in jeder Liste, eine Rangliste der speicherhungrigen Ordner und die bisher freigegebene Gesamtmenge.
- **Swiper** — Gehen Sie Fotos und Videos einzeln durch, die ältesten zuerst: nach links wischen zum Löschen, nach rechts zum Behalten. Nichts wird entfernt, bevor Sie am Ende bestätigen.
- **Geplantes Aufräumen** — Wöchentlich oder monatlich im Hintergrund, bei ausreichendem Akku: eine Benachrichtigung oder automatisches Bereinigen nur von offensichtlichem Datenmüll, der älter als 24 Stunden ist. Bereinigte Dateien landen immer zuerst im 30-Tage-Papierkorb von LUSTRUM.
- **Bestes Foto & ähnliche Videos** — In jeder Gruppe ähnlicher Fotos wird die schärfste Kopie zuerst vorgeschlagen. Ähnliche Videos werden an einem Bild aus der Mitte und fast gleicher Länge erkannt.
- **Systemgestützte Cache-Verkleinerung** — Bittet Android, den Cache anderer Apps durch Speicheranforderung zu leeren. Das Ergebnis hängt vom Gerät ab; keine Root-Magie. Auf gerooteten Telefonen nutzt es zusätzlich Root, um alle Caches zu leeren.
- **Kopiernachweis** — Löschen Sie nur, was nachweislich woanders existiert: SHA-256-Vergleich mit einer SD-Karte, einem USB-Stick oder einer sha256sum-Liste Ihres Backups. Eine Fingerabdruck-Datei erlaubt auch den Vergleich zweier Geräte ganz ohne Netzwerk.
- **Foto-Duell** — Ähnliche Fotos treten paarweise gegeneinander an; Sie tippen auf das, das bleiben soll, bis pro Gruppe ein Sieger übrig ist.
- **Speicher-Tagebuch** — Jeder Scan hinterlässt eine kleine lokale Zusammenfassung: welche Ordner seit dem letzten Mal gewachsen sind und wann der Speicher ungefähr voll ist.
- **Probe-Quarantäne & Aufräumbeleg** — Gelöschte Dateien können 7 Tage versteckt bleiben, bevor sie überhaupt im Papierkorb landen. Ein per Hash verkettetes lokales Protokoll hält alles fest, was LUSTRUM entfernt hat.
- **Rezepte, Ritual, Weitergabe** — Aufräumregeln als teilbarer reiner Text, ein geführter Durchgang durch Fotos, die fünf Jahre oder älter sind, papierähnliche Gebrauchsfotos und eine Checkliste vor dem Verkauf des Telefons.

## In Aktion sehen

Echte Screenshots und Bildschirmaufnahmen von LUSTRUM auf einem Android-Emulator mit erzeugten Beispieldateien — nicht auf einem echten Telefon.

![Start: Speicher auf einen Blick und Scan mit einem Tipp](media/home-after.png)
![Gefundener Datenmüll, bereit zur Prüfung](media/files-junk.png)
![Identische Dateien, pro Gruppe bleibt eine Kopie](media/dupes-exact.png)
![Ähnliche Fotos: die schärfste Kopie bleibt](media/dupes-similar.png)
![Swiper: wischen zum Behalten oder Löschen, nichts wird ohne Bestätigung entfernt](media/swiper-marked.png)
![Geplantes Aufräumen, sicheres Löschen und Cache-Verkleinerung](media/schedule.png)
![Werkstatt: Ritual, Rezepte, Journal, Quarantäne, Kopiernachweis](media/lab.png)

**Kurze Demovideos:** [▶ Telefon scannen](media/scan.mp4) · [▶ Duplikate finden](media/dupes.mp4) · [▶ Swiper in Aktion](media/swiper.mp4) · [▶ Automatisches Aufräumen planen](media/schedule.mp4)

## Privat von Grund auf

Die meisten Reiniger leben von Werbung und Daten. LUSTRUM ist umgekehrt gebaut.

- Keine INTERNET-Berechtigung im Manifest — prüfbar in den App-Infos des Systems.
- Keine Konten, keine Analyse, keine Werbung, keine Kaufaufforderungen.
- Jedes Löschen wird bestätigt; bei Mediendateien übernimmt das den Systemdialog von Android.
- Eingebaute Sicherheitsprüfungen: Motion Photos und HDR-Fotos werden nie neu komprimiert, in den letzten 24 Stunden geänderte Dateien gelten nie als Datenmüll, und außerhalb des gemeinsamen Speichers lässt sich nichts löschen.
- Das geplante Aufräumen betrifft nur offensichtlichen Datenmüll älter als 24 Stunden und verschiebt ihn immer zuerst in den LUSTRUM-Papierkorb, nie direkt in die Löschung.

## Der Vergleich

Mit den bekanntesten Reinigern, nach deren öffentlichen Beschreibungen (November 2026). Die Felder der Mitbewerber stammen aus öffentlichen Beschreibungen und wurden von uns nicht getestet. Komprimierung (nur JPEG) und Zeitplan (nur offensichtlicher Datenmüll) sind bei LUSTRUM teilweise umgesetzt; ausgereifte Tools wie SD Maid SE leisten mehr.

| | LUSTRUM | CCleaner | SD Maid SE | Files by Google | Norton Clean / Avast Cleanup |
|---|:---:|:---:|:---:|:---:|:---:|
| Werbefrei | ✓ | ✗ | ✓ | ✓ | ✗ |
| Kein Internetzugriff, keine Telemetrie | ✓ | ✗ | ~ | ✗ | ✗ |
| Open Source | ✓ | ✗ | ✓ | ✗ | ✗ |
| Duplikate und ähnliche Fotos | ✓ | ~ | ✓ | ~ | ✓ |
| Reste deinstallierter Apps | ~ | ✓ | ✓ | ✗ | ~ |
| Foto-Komprimierung | ~ | ✓ | ✓ | ✗ | ~ |
| Geplante Reinigung | ~ | ~ | ✓ | ✗ | ✓ |
| „RAM-Boost“ | ~ | ✓ | ✗ | ✗ | ✓ |
| Root-/Shizuku-Unterstützung | ~ | ✗ | ✓ | ✗ | ✗ |

✓ ja · ~ teilweise oder kostenpflichtig · ✗ nein · — bewusst nicht vorhanden

## Was es bewusst nicht tut

- „RAM-Boost“ und das Beenden von Hintergrund-Apps. Android verwaltet den Speicher selbst; diese Schaltflächen helfen nicht und kosten Akku.
- Garantiertes Ein-Tipp-Leeren der Caches anderer Apps. Android verbietet das ohne Sonderrechte; LUSTRUM bietet eine systemgestützte Verkleinerung (Ergebnis variiert) und verlinkt auf den Speicherbildschirm jeder App.
- iOS. Das System erlaubt keine Bereinigung außerhalb des eigenen Bereichs einer App.
- Aggressive Hintergrundautomatik. Das geplante Aufräumen berührt nur offensichtlichen Datenmüll älter als 24 Stunden, nie Ihre Fotos oder Dokumente.
- In die Android/data-Ordner anderer Apps schauen. Android 11+ sperrt das für jede normale App; nur Root oder Shizuku können es. LUSTRUM nutzt Root nur für die Cache-Verkleinerung und unterstützt Shizuku nicht.

## Berechtigungen in einfachen Worten

| Berechtigung | Wofür |
|---|---|
| Medien | Durchsucht Fotos, Videos und Audio. Zum Löschen fragt Android nach Bestätigung. |
| Zugriff auf alle Dateien (optional) | Dokumente, Datenmüll, Reste, leere Ordner und Komprimierung. |
| Nutzungszugriff (optional) | Cache-Größe pro App und letzte Nutzung. |
| Paketentfernung | Erlaubt das Deinstallieren einer App aus der Liste. |

## LUSTRUM holen

Beta — Version 0.9.1. Direkte Installation, ohne Store-Konto.

1. Laden Sie die APK aus der neuesten veröffentlichten Version herunter.
2. Erlauben Sie die Installation aus dieser Quelle, wenn Android fragt.
3. Öffnen Sie LUSTRUM, gewähren Sie Medienzugriff und tippen Sie auf Scannen. Optionaler Zusatzzugriff schaltet Dokumente, Reste und Komprimierung frei.

## Bauen

JDK 21, Android SDK, Gradle 8.14+: `gradle assembleRelease` ausführen (`gradle testDebugUnitTest` startet die Unit-Tests). Die APK liegt in `app/build/outputs/apk/release/`. Der Workflow Build APK testet, baut und veröffentlicht für jede neue Version auf main ein Release. Release APKs are signed only with the maintainer's private key (kept in repository secrets, never in the repo); a build without it is an insecure test build (`lustrum-test-INSECURE.apk`). Versions signed earlier with the former public key must be uninstalled once.

## Signing the Android APK

Release APKs are signed **only** with a private key read from environment variables (`LUSTRUM_KEYSTORE`, `LUSTRUM_STORE_PASS`, `LUSTRUM_KEY_PASS`, `LUSTRUM_KEY_ALIAS`). Without them the build is signed with the Android debug key and named `lustrum-test-INSECURE.apk`: never distribute it. No key is kept in the repository.

1. Generate a key once and keep it and its passwords safe, outside the repo: `keytool -genkeypair -v -keystore lustrum.jks -alias lustrum -keyalg RSA -keysize 4096 -validity 10000`
2. Add repository secrets (Settings, Secrets and variables, Actions): `ANDROID_KEYSTORE_B64` (output of `base64 -w0 lustrum.jks`), `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS`, `ANDROID_KEY_PASSWORD`. A `v*` tag without them fails.
3. Publish the certificate SHA-256 fingerprint (shown in the job summary, from `apksigner verify --print-certs`) so anyone can verify the APK.

APKs previously signed with the old public key (now removed) must be uninstalled and installed again once.

## Stand

Beta. 38 Unit-Tests, 14 instrumentierte Tests auf einem Android-Emulator und ein Smoke-Test des minifizierten Release-Builds laufen in der CI; noch nicht auf einem echten Telefon getestet. Die Übersetzungen sind maschinell und nicht von Muttersprachlern geprüft. Builds ab 0.4.0 teilen einen Signaturschlüssel, Updates werden also über die alte Version installiert (ab 0.3.0 oder früher einmal deinstallieren).

---

Veröffentlicht unter der Apache-2.0-Lizenz. © 2026 Alexandru-Ionuț Chiuță (Alexio)
