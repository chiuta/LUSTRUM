[English](README.md) · [Română](README.ro.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Español](README.es.md) · [Português](README.pt.md) · [Deutsch](README.de.md) · [Magyar](README.hu.md) · [Українська](README.uk.md) · [Romani čhib](README.rmy.md) · **Türkçe** · [Qırımtatarca](README.crh.md) · [Русский](README.ru.md) · [Српски](README.sr.md) · [Slovenčina](README.sk.md) · [Български](README.bg.md) · [Hrvatski](README.hr.md) · [Ελληνικά](README.el.md) · [ייִדיש](README.yi.md) · [Čeština](README.cs.md) · [Polski](README.pl.md) · [Հայերեն](README.hy.md) · [Русиньскый язык](README.rue.md) · [Shqip](README.sq.md) · [Македонски](README.mk.md) · [Esperanto](README.eo.md) · [Latina](README.la.md)

# LUSTRUM

> **Telefonunuzu geri kazanın. Hiçbir şey ondan dışarı çıkmaz.**

LUSTRUM gereksiz dosyaları, kopyaları, birbirine benzeyen fotoğrafları ve uygulama artıklarını bulur — ve yalnızca sizin onayınızla temizler. INTERNET izni yoktur, bu yüzden fiziksel olarak hiçbir şeyi hiçbir yere gönderemez.

**Sürüm: 0.8.0 · Son güncelleme: 26 Kasım 2026**

[lustrum.chiuta.ro/](https://lustrum.chiuta.ro/)

## Ne yapar

- **Tek bakışta depolama** — Kullanılan ve boş alan; görüntüler, video, ses, belgeler ve arşivler olarak ayrıştırılmış.
- **Büyük, eski ve gereksiz dosyalar** — 50 MB'tan büyük dosyalar, bir yıldır dokunulmamış dosyalar, geçici dosyalar, küçük resimler, çöp kutusu ve yarım kalan indirmeler.
- **Birebir kopyalar** — Önce boyuta, sonra hızlı bir parmak izine, sonra tam SHA-256'ya göre eşleştirilir. Varsayılan olarak en eski kopya korunur.
- **Birbirine benzeyen fotoğraflar** — Algısal karma (perceptual hashing) yeniden boyutlandırılmış, yeniden kaydedilmiş ve tekrarlanan çekimleri bulur; zincirleme olmadan gruplandırır. Her grubu siz incelersiniz; varsayılan olarak en büyük kopya korunur.
- **Uygulama artıkları** — Çoktan kaldırdığınız uygulamalardan geride kalan klasörler ve boş klasörler.
- **Fotoğraf sıkıştırma** — Büyük JPEG dosyalarını yeniden kodlar ve yalnızca sonuç en az %20 daha küçükse değiştirir. EXIF korunur; Motion Photo ve HDR çekimleri atlanır.
- **Uygulamalar, önbellekler ve kullanılmayanlar** — Uygulama başına önbellek boyutu, son kullanım tarihi, ayarlarına veya kaldırmaya tek dokunuş.
- **Cihaz durumu** — RAM, pil seviyesi ve sıcaklığı — salt okunur, bilgi amaçlı.
- **Bulanık ve karanlık fotoğraflar** — Her fotoğrafın küçük bir kopyası üzerinde keskinliği ve parlaklığı ölçer ve olası başarısız çekimleri sizin incelemeniz için listeler.
- **Geri alınabilir güvenli silme** — İsteğe bağlı LUSTRUM çöp kutusu: silinen dosyalar 30 gün bekler ve geri yüklenebilir; çöp kutusunu boşalttığınızda yer açılır.
- **Önizlemeler ve en büyük klasörler** — Her listede küçük resimler, depolamanızı yiyen klasörlerin sıralaması ve şimdiye kadar açtığınız yerin toplamı.
- **Swiper** — Fotoğraf ve videoları en eskiden başlayarak tek tek gözden geçirin: silmek için sola, tutmak için sağa kaydırın. Sonda onaylayana kadar hiçbir şey kaldırılmaz.
- **Zamanlanmış temizlik** — Haftalık veya aylık, arka planda, pil iyi durumdayken: bir bildirim ya da yalnızca 24 saatten eski bariz gereksiz dosyaların otomatik temizliği. Temizlenen dosyalar her zaman önce 30 günlük LUSTRUM çöp kutusuna gider.
- **En iyi fotoğraf ve benzer videolar** — Birbirine benzeyen her grupta en keskin kopya ilk olarak önerilir. Benzer videolar, ortadaki bir kare ve neredeyse aynı süreye göre eşleştirilir.
- **Sistem destekli önbellek temizliği** — Depolama alanı isteyerek Android'den diğer uygulamaların önbellek verilerini boşaltmasını ister. Sonuçlar cihaza göre değişir; root düzeyinde sihir yoktur. Root'lu telefonlarda tüm önbellekleri temizlemek için root'u da kullanır.

## Çalışırken görün

LUSTRUM'un, üretilmiş örnek dosyalarla bir Android emülatöründe çalışırken alınmış gerçek ekran görüntüleri ve ekran kayıtları — fiziksel bir telefonda değil.

![Ana ekran: tek bakışta depolama ve tek dokunuşla tarama](media/home-after.png)
![Bulunan gereksiz dosyalar, incelemeye hazır](media/files-junk.png)
![Aynı dosyalar, her grupta bir kopya korunur](media/dupes-exact.png)
![Birbirine benzeyen fotoğraflar: en keskin kopya korunur](media/dupes-similar.png)
![Swiper: tutmak veya silmek için kaydırın, siz onaylayana kadar hiçbir şey kaldırılmaz](media/swiper-marked.png)
![Zamanlanmış temizlik, güvenli silme ve önbellek temizliği](media/schedule.png)

**Kısa tanıtım videoları:** [▶ Telefonu tarama](media/scan.mp4) · [▶ Kopyaları bulma](media/dupes.mp4) · [▶ Swiper iş başında](media/swiper.mp4) · [▶ Otomatik temizliği zamanlama](media/schedule.mp4)

## Tasarımdan gelen gizlilik

Çoğu temizleyici ekmeğini reklamdan ve verilerden kazanır. LUSTRUM bunun tersine kurulmuştur.

- Manifestte INTERNET izni yok — bunu sisteminizdeki uygulama bilgilerinden doğrulayabilirsiniz.
- Hesap, analiz, reklam ve satın alma istemi yok.
- Her silme önce onaylanır; medya silmeleri Android'in kendi sistem iletişim kutusundan geçer.
- Yerleşik güvenlik denetimleri: Motion Photo ve HDR fotoğraflar asla yeniden sıkıştırılmaz, son 24 saatte değişen dosyalar asla gereksiz sayılmaz ve paylaşılan depolamanın dışındaki hiçbir şey silinemez.
- Zamanlanmış temizlik yalnızca 24 saatten eski bariz gereksiz dosyalara işlem yapar ve bunları her zaman önce LUSTRUM çöp kutusuna taşır, asla doğrudan silmez.

## Karşılaştırma

En bilinen temizleyicilerle, kamuya açık açıklamalarına dayanarak (Kasım 2026). Rakip hücreleri kamuya açık açıklamalardan gelir ve tarafımızca test edilmemiştir. LUSTRUM'un sıkıştırması (yalnızca JPEG) ve zamanlaması (yalnızca bariz gereksiz dosyalar) kısmidir; SD Maid SE gibi olgun araçlar daha fazlasını yapar.

| | LUSTRUM | CCleaner | SD Maid SE | Files by Google | Norton Clean / Avast Cleanup |
|---|:---:|:---:|:---:|:---:|:---:|
| Reklamsız | ✓ | ✗ | ✓ | ✓ | ✗ |
| İnternet erişimi ve telemetri yok | ✓ | ✗ | ~ | ✗ | ✗ |
| Açık kaynak | ✓ | ✗ | ✓ | ✗ | ✗ |
| Kopyalar ve benzer fotoğraflar | ✓ | ~ | ✓ | ~ | ✓ |
| Kaldırılmış uygulama artıkları | ~ | ✓ | ✓ | ✗ | ~ |
| Fotoğraf sıkıştırma | ~ | ✓ | ✓ | ✗ | ~ |
| Zamanlanmış temizlik | ~ | ~ | ✓ | ✗ | ✓ |
| “RAM hızlandırma” | ~ | ✓ | ✗ | ✗ | ✓ |
| Root / Shizuku desteği | ~ | ✗ | ✓ | ✗ | ✗ |

✓ evet · ~ kısmi veya ücretli · ✗ hayır · — sunulmuyor, bilerek

## Yapmayacağı şeyler — bilerek

- “RAM hızlandırma” ve arka plan uygulaması sonlandırıcılar. Android belleği kendisi yönetir; bu düğmeler işe yaramaz ve pili tüketir.
- Diğer uygulamaların önbelleklerinin tek dokunuşla garantili temizlenmesi. Android bunu özel ayrıcalıklar olmadan yasaklar; LUSTRUM sistem destekli bir temizlik (sonuçlar değişir) sunar ve her uygulamanın depolama ekranına bağlantı verir.
- iOS. Sistem, bir uygulamanın kendi korumalı alanı dışında temizliğe izin vermez.
- Agresif arka plan otomasyonu. Zamanlanmış temizlik yalnızca 24 saatten eski bariz gereksiz dosyalara dokunur, fotoğraflarınıza veya belgelerinize asla.
- Diğer uygulamaların Android/data klasörlerinin içine bakmak. Android 11+ bunu her normal uygulama için engeller; yalnızca root veya Shizuku yapabilir. LUSTRUM root'u yalnızca önbellek temizliği için kullanır ve Shizuku'yu desteklemez.

## İzinler, sade bir dille

| İzin | Neden |
|---|---|
| Medya | Fotoğrafları, videoyu ve sesi tarar. Silme işlemi için Android'den onay istenir. |
| Tüm dosyalara erişim (isteğe bağlı) | Belgeler, gereksiz dosyalar, artıklar, boş klasörler ve sıkıştırma. |
| Kullanım erişimi (isteğe bağlı) | Uygulama başına önbellek boyutu ve her uygulamanın en son ne zaman kullanıldığı. |
| Paket kaldırma | Listeden bir uygulamayı kaldırmanızı sağlar. |

## LUSTRUM'u edinin

Beta — sürüm 0.8.0. Doğrudan kurulur; mağaza hesabı gerekmez.

1. APK'yı en son sürümden indirin.
2. Android sorduğunda bu kaynaktan kuruluma izin verin.
3. LUSTRUM'u açın, medya erişimi verin ve Tara'ya dokunun. İsteğe bağlı ek erişim belgelerin, artıkların ve sıkıştırmanın kilidini açar.

## Derleme

JDK 21, Android SDK, Gradle 8.14+: `gradle assembleRelease` çalıştırın (`gradle testDebugUnitTest` birim testlerini çalıştırır). APK `app/build/outputs/apk/release/` içinde oluşur. Build APK iş akışı, main'e gönderilen her yeni sürüm için test eder, derler ve bir sürüm yayımlar. APK'lar depoda tutulan kararlı bir genel anahtarla imzalanır (`tools/lustrum-public.jks`), böylece güncellemeler birbirinin üzerine kurulur; kendi dağıtımınız için anahtarınızı depo gizli anahtarları olarak ekleyin (`LUSTRUM_KEYSTORE_B64`, `LUSTRUM_STORE_PASS`, `LUSTRUM_KEY_PASS`, `LUSTRUM_KEY_ALIAS`).

## Durum

Beta. 25 birim testi, bir Android emülatöründe 11 enstrümantasyon testi ve küçültülmüş sürüm derlemesinin bir duman testi CI'da çalışır; henüz fiziksel bir telefonda test edilmedi. Çeviriler makine yapımıdır ve ana dili konuşanlarca gözden geçirilmemiştir. 0.4.0'dan itibaren derlemeler tek bir imza anahtarını paylaşır, böylece güncellemeler eski sürümün üzerine kurulur (0.3.0 veya öncesinden bir kez kaldırın).

---

MIT lisansı altında yayımlanmıştır. © 2026 Alexandru-Ionuț Chiuță (Alexio)
