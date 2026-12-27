# Jurnal de modificări

Istoricul versiunilor până la 0.9.1 este în [lansările de pe GitHub](https://github.com/chiuta/LUSTRUM/releases).

## Nelansat — 2026-12-26

* Buton „Caută versiune nouă” pe ecranul Acasă, lângă versiunea instalată: deschide în browser pagina de lansări de pe github.com, doar la apăsare. GitHub vă va vedea adresa IP; LUSTRUM nu face nicio cerere de rețea și nu primește permisiunea INTERNET.
* Versiunea rămâne 0.9.1: cheia de semnare implicită este publică (`tools/lustrum-public.jks`).
* CI: fără secretele de semnare (`LUSTRUM_KEYSTORE_B64` etc.) APK-ul se compilează și se testează, dar nu se publică nicio lansare; o lansare existentă nu se mai suprascrie.
