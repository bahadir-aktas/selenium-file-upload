# selenium-file-upload

Bir web sitesine dosya yükleme işlemini **Selenium** ile otomatik deneyen test projesi. Testler Chrome'u arka planda açar, dosyayı seçer, siteye yükler ve sonucu kontrol eder.

Deneme için herkese açık [the-internet](https://the-internet.herokuapp.com/upload) test sitesi kullanılır.

## Testler nasıl çalışır?

**1. Ön kontrol**

Tarayıcı siteye gider ve sayfa başlığının doğru olduğuna bakar. Site açılmıyorsa yükleme testleri boşuna çalıştırılmaz, atlanır.

**2. Yükleme**

Aşağıdaki işlem her dosya için ayrı ayrı yapılır:

1. Dosyanın bilgisayarda var olduğuna bakılır.
2. Türünün uygun olduğuna bakılır. Yalnız `zip`, `jpeg` ve `png` kabul edilir.
3. Dosya siteye yüklenir ve "File Uploaded!" yazısı beklenir.
4. Sitede görünen dosya adının, yüklenen dosyanın adıyla aynı olduğu doğrulanır.

Bir adım başarısız olursa o dosyanın testi hata verir ve nedeni ekrana yazılır.

## Denenen dosyalar

Yükleme testi beş dosyayla çalışır. Son ikisi, hatalı dosyaların yakalandığını gösterir:

| Dosya | Sonuç |
|---|---|
| `asd upload demo test.jpeg` | Yüklenir |
| `ASD.png` | Yüklenir |
| `test.zip` | Yüklenir |
| `abc.txt` | Reddedilir: dosya türü uygun değil |
| `noexists.zip` | Reddedilir: böyle bir dosya yok |

## Dosyalar

Kodun tamamı `src/test/java/com/example` klasöründedir:

| Dosya | Ne işe yarar? |
|---|---|
| `A_preCheckTest.java` | Ön kontrol testi |
| `B_fileUploadTest.java` | Yükleme testi ve denenen dosyaların listesi |
| `fileUploadHelper.java` | Bir dosyanın kontrol ve yükleme adımlarını sırayla çalıştırır, sonucu yazar |
| `fileExistenceChecker.java` | Dosyanın var olduğuna bakar |
| `fileTypeValidator.java` | Dosya türünün uygun olduğuna bakar |
| `fileUploader.java` | Dosyayı siteye yükler ve sonucu kontrol eder |
| `driverManager.java`, `testStatus.java` | Açık tarayıcıyı ve ön kontrolün sonucunu iki test arasında paylaşır |
| `Config.java` | Ayar dosyası okumak için yazılmış sınıf; testler şu an bunu kullanmaz |

## Teknolojiler

Java 17 · Selenium 4 · JUnit 4 · Maven

Proje Linux üzerinde geliştirildi; testler ChromeDriver'ı `/usr/local/bin/chromedriver` yolunda arar.
