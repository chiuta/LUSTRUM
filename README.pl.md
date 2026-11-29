[English](README.md) · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · [Deutsch](README.de.md) · [Magyar](README.hu.md) · [Українська](README.uk.md) · [Romani čhib](README.rmy.md) · [Türkçe](README.tr.md) · [Qırımtatarca](README.crh.md) · [Русский](README.ru.md) · [Српски](README.sr.md) · [Slovenčina](README.sk.md) · [Български](README.bg.md) · [Hrvatski](README.hr.md) · [Ελληνικά](README.el.md) · [ייִדיש](README.yi.md) · [Čeština](README.cs.md) · **Polski** · [Հայերեն](README.hy.md) · [Русиньскый язык](README.rue.md) · [Shqip](README.sq.md) · [Македонски](README.mk.md) · [Esperanto](README.eo.md) · [Latina](README.la.md)

# LUSTRUM

> **Odzyskaj swój telefon. Nic z niego nie wychodzi.**

LUSTRUM znajduje śmieci, duplikaty, podobne zdjęcia i pozostałości po aplikacjach — i czyści je tylko za Twoją zgodą. Nie ma uprawnienia INTERNET, więc fizycznie nie może nigdzie nic wysłać.

**Wersja: 0.8.0 · Ostatnia aktualizacja: 26 listopada 2026**

[lustrum.chiuta.ro/](https://lustrum.chiuta.ro/)

## Co robi

- **Pamięć w pigułce** — Zajęte i wolne miejsce, podzielone na obrazy, wideo, dźwięk, dokumenty i archiwa.
- **Duże, stare i zbędne pliki** — Pliki powyżej 50 MB, nietknięte od roku, pliki tymczasowe, miniatury, kosz i przerwane pobierania.
- **Dokładne duplikaty** — Dopasowanie według rozmiaru, potem szybkiego odcisku, a na końcu pełnego SHA-256. Domyślnie zachowywana jest najstarsza kopia.
- **Podobne zdjęcia** — Hashowanie percepcyjne znajduje zdjęcia zmniejszone, ponownie zapisane i powtórzone ujęcia, grupowane bez łańcuchowania. Każdą grupę przeglądasz sam; domyślnie zachowywana jest największa kopia.
- **Pozostałości po aplikacjach** — Foldery pozostawione przez dawno odinstalowane aplikacje oraz puste foldery.
- **Kompresja zdjęć** — Ponownie koduje duże pliki JPEG i zastępuje je tylko wtedy, gdy wynik jest co najmniej o 20% mniejszy. EXIF jest zachowywany; Motion Photos i zdjęcia HDR są pomijane.
- **Aplikacje, pamięci podręczne i nieużywane** — Rozmiar pamięci podręcznej według aplikacji, data ostatniego użycia, jedno dotknięcie do jej ustawień lub do odinstalowania.
- **Stan urządzenia** — RAM, poziom i temperatura baterii — tylko do odczytu, informacyjnie.
- **Rozmazane i ciemne zdjęcia** — Mierzy ostrość i jasność na małej kopii każdego zdjęcia i wypisuje prawdopodobne nieudane ujęcia do przejrzenia.
- **Bezpieczne usuwanie z możliwością cofnięcia** — Opcjonalny kosz LUSTRUM: usunięte pliki czekają 30 dni i można je przywrócić; miejsce zwalnia się po opróżnieniu kosza.
- **Podglądy i największe foldery** — Miniatury na każdej liście, ranking folderów zajmujących najwięcej pamięci i bieżąca suma zwolnionego miejsca.
- **Swiper** — Przeglądaj zdjęcia i filmy jedno po drugim, od najstarszych: przesuń w lewo, aby usunąć, w prawo, aby zachować. Nic nie zostanie usunięte, dopóki na końcu nie potwierdzisz.
- **Zaplanowane czyszczenie** — Co tydzień lub co miesiąc, w tle, przy dobrym stanie baterii: powiadomienie albo automatyczne wyczyszczenie tylko oczywistych śmieci starszych niż 24 godziny. Wyczyszczone pliki zawsze trafiają najpierw do 30-dniowego kosza LUSTRUM.
- **Najlepsze zdjęcie i podobne filmy** — W każdej grupie podobnych zdjęć jako pierwsza proponowana jest najostrzejsza kopia. Podobne filmy są dopasowywane po środkowej klatce i niemal identycznej długości.
- **Czyszczenie pamięci podręcznej wspomagane przez system** — Prosi Androida o zwolnienie danych z pamięci podręcznej innych aplikacji poprzez żądanie miejsca w pamięci. Wyniki zależą od urządzenia; nie ma magii na poziomie roota. Na telefonach z rootem używa też roota do wyczyszczenia wszystkich pamięci podręcznych.

## Zobacz w działaniu

Prawdziwe zrzuty ekranu i nagrania ekranu LUSTRUM działającego na emulatorze Androida z wygenerowanymi przykładowymi plikami — nie na fizycznym telefonie.

![Ekran główny: pamięć w pigułce i skanowanie jednym dotknięciem](media/home-after.png)
![Znalezione zbędne pliki, gotowe do przejrzenia](media/files-junk.png)
![Identyczne pliki, w każdej grupie zostaje jedna kopia](media/dupes-exact.png)
![Podobne zdjęcia: zachowywana jest najostrzejsza kopia](media/dupes-similar.png)
![Swiper: przesuń, aby zachować lub usunąć, nic nie jest usuwane, dopóki nie potwierdzisz](media/swiper-marked.png)
![Zaplanowane czyszczenie, bezpieczne usuwanie i czyszczenie pamięci podręcznej](media/schedule.png)

**Krótkie filmy demonstracyjne:** [▶ Skanowanie telefonu](media/scan.mp4) · [▶ Wyszukiwanie duplikatów](media/dupes.mp4) · [▶ Swiper w akcji](media/swiper.mp4) · [▶ Planowanie automatycznego czyszczenia](media/schedule.mp4)

## Prywatny z założenia

Większość czyszczących aplikacji zarabia na reklamach i danych. LUSTRUM zbudowano odwrotnie.

- Brak uprawnienia INTERNET w manifeście — możesz to sprawdzić w informacjach o aplikacji w swoim systemie.
- Bez kont, bez analityki, bez reklam, bez zachęt do zakupu.
- Każde usunięcie jest najpierw potwierdzane; usuwanie multimediów przechodzi przez własne systemowe okno dialogowe Androida.
- Wbudowane zabezpieczenia: Motion Photos i zdjęcia HDR nigdy nie są ponownie kompresowane, pliki zmienione w ostatnich 24 godzinach nigdy nie są uznawane za śmieci, a nic spoza pamięci współdzielonej nie może zostać usunięte.
- Zaplanowane czyszczenie działa tylko na oczywiste śmieci starsze niż 24 godziny i zawsze najpierw przenosi je do kosza LUSTRUM, nigdy bezpośrednio do usunięcia.

## Jak wypada w porównaniu

Na tle najbardziej znanych czyszczących aplikacji, na podstawie ich publicznych opisów (listopad 2026). Komórki dotyczące konkurencji pochodzą z publicznych opisów i nie były przez nas testowane. Kompresja LUSTRUM (tylko JPEG) i planowanie (tylko oczywiste śmieci) są częściowe; dojrzałe narzędzia, takie jak SD Maid SE, robią więcej.

| | LUSTRUM | CCleaner | SD Maid SE | Files by Google | Norton Clean / Avast Cleanup |
|---|:---:|:---:|:---:|:---:|:---:|
| Bez reklam | ✓ | ✗ | ✓ | ✓ | ✗ |
| Bez dostępu do internetu i telemetrii | ✓ | ✗ | ~ | ✗ | ✗ |
| Otwarty kod źródłowy | ✓ | ✗ | ✓ | ✗ | ✗ |
| Duplikaty i podobne zdjęcia | ✓ | ~ | ✓ | ~ | ✓ |
| Pozostałości po odinstalowanych aplikacjach | ~ | ✓ | ✓ | ✗ | ~ |
| Kompresja zdjęć | ~ | ✓ | ✓ | ✗ | ~ |
| Zaplanowane czyszczenie | ~ | ~ | ✓ | ✗ | ✓ |
| „RAM boost” | ~ | ✓ | ✗ | ✗ | ✓ |
| Obsługa root / Shizuku | ~ | ✗ | ✓ | ✗ | ✗ |

✓ tak · ~ częściowo lub płatnie · ✗ nie · — nieoferowane, celowo

## Czego nie zrobi — celowo

- „RAM boost” i zabijaczy aplikacji w tle. Android sam zarządza pamięcią; te przyciski nie pomagają i rozładowują baterię.
- Gwarantowanego czyszczenia jednym dotknięciem pamięci podręcznej innych aplikacji. Android zabrania tego bez specjalnych uprawnień; LUSTRUM oferuje czyszczenie wspomagane przez system (wyniki są różne) i odnośniki do ekranu pamięci każdej aplikacji.
- iOS. System nie pozwala na czyszczenie poza własną piaskownicą aplikacji.
- Agresywnej automatyzacji w tle. Zaplanowane czyszczenie dotyka tylko oczywistych śmieci starszych niż 24 godziny, nigdy Twoich zdjęć ani dokumentów.
- Zaglądania do folderów Android/data innych aplikacji. Android 11+ blokuje to każdej zwykłej aplikacji; może to tylko root lub Shizuku. LUSTRUM używa roota wyłącznie do czyszczenia pamięci podręcznej i nie obsługuje Shizuku.

## Uprawnienia prostymi słowami

| Uprawnienie | Po co |
|---|---|
| Multimedia | Skanuje zdjęcia, wideo i dźwięk. Przy usuwaniu Android prosi o potwierdzenie. |
| Dostęp do wszystkich plików (opcjonalny) | Dokumenty, śmieci, pozostałości, puste foldery i kompresja. |
| Dostęp do danych o użyciu (opcjonalny) | Rozmiar pamięci podręcznej według aplikacji i kiedy każda aplikacja była ostatnio używana. |
| Usuwanie pakietów | Pozwala odinstalować aplikację z listy. |

## Pobierz LUSTRUM

Beta — wersja 0.8.0. Instaluje się bezpośrednio; konto w sklepie nie jest potrzebne.

1. Pobierz APK z najnowszego wydania.
2. Zezwól na instalację z tego źródła, gdy Android o to zapyta.
3. Otwórz LUSTRUM, przyznaj dostęp do multimediów i dotknij Skanuj. Opcjonalny dodatkowy dostęp odblokowuje dokumenty, pozostałości i kompresję.

## Budowanie

JDK 21, Android SDK, Gradle 8.14+: uruchom `gradle assembleRelease` (`gradle testDebugUnitTest` uruchamia testy jednostkowe). APK pojawia się w `app/build/outputs/apk/release/`. Przepływ pracy Build APK testuje, buduje i publikuje wydanie dla każdej nowej wersji wypchniętej do main. APK są podpisywane stabilnym kluczem publicznym przechowywanym w repozytorium (`tools/lustrum-public.jks`), więc aktualizacje instalują się jedna na drugiej; do własnej dystrybucji dodaj swój klucz jako sekrety repozytorium (`LUSTRUM_KEYSTORE_B64`, `LUSTRUM_STORE_PASS`, `LUSTRUM_KEY_PASS`, `LUSTRUM_KEY_ALIAS`).

## Status

Beta. W CI działa 25 testów jednostkowych, 11 testów instrumentalnych na emulatorze Androida i test dymny zminifikowanej wersji release; jeszcze nie testowano na fizycznym telefonie. Tłumaczenia są maszynowe i nie zostały sprawdzone przez rodzimych użytkowników języka. Wersje od 0.4.0 współdzielą jeden klucz podpisu, więc aktualizacje instalują się na starej wersji (od 0.3.0 lub wcześniejszej odinstaluj raz).

---

Wydano na licencji MIT. © 2026 Alexandru-Ionuț Chiuță (Alexio)
