# selenium-file-upload

Bir web sitesine dosya yükleme işlemini **Selenium** ile otomatik deneyen, **iki aşamalı** bir test projesi. Birinci aşama sitenin kullanılabilir olduğunu doğrular; ikinci aşama ancak birincisi geçerse çalışır, dosyaları yükler ve sonucu kontrol eder.

Deneme için herkese açık [the-internet](https://the-internet.herokuapp.com/upload) test sitesi kullanılır.

> Bu, iki aşamalı test yapısının **gelişmiş hâlidir**. Yapının en sade örneği: [selenium-maven-project](https://github.com/bahadir-aktas/selenium-maven-project)

## İki aşamalı test

```
1. AŞAMA: Ön kontrol                  2. AŞAMA: Dosya yükleme

Doğru site açılıyor mu?  -- evet -->  Beş dosya sırayla denenir
          |
          +--------------- hayır -->  Yükleme testleri atlanır
```

**Neden iki aşama?** Ön kontrol olmasaydı, site açılmadığında bütün yükleme testleri başarısız olur ve sorun dosya yüklemedeymiş gibi görünürdü. Ön kontrol bu iki durumu birbirinden ayırır:

| Ne oldu? | Test sonucu | Ne anlama gelir? |
|---|---|---|
| Ön kontrol geçmedi | 1 test hata verir, 5 test atlanır | Siteye ulaşılamadı; yükleme hiç denenmedi |
| Ön kontrol geçti, bir dosya yüklenemedi | Yalnız o dosyanın testi hata verir | Site çalışıyor; sorun o dosyada ya da yüklemede |

### 1. Aşama: Ön kontrol

1. Chrome arka planda açılır ve sitenin dosya yükleme sayfasına gidilir.
2. Sayfa başlığının "The Internet" olduğu doğrulanır. Böylece yalnız bir sayfanın değil, **doğru sitenin** açıldığı anlaşılır.
3. Başlık doğruysa ön kontrol "geçti" olarak işaretlenir; ikinci aşama bu işarete bakar.
4. Tarayıcı kapatılmaz, ikinci aşama aynı tarayıcıyla devam eder.

### 2. Aşama: Dosya yükleme

Her dosyadan önce birinci aşamanın sonucuna bakılır; geçmediyse o test atlanır. Geçtiyse:

1. Dosyanın bilgisayarda var olduğuna bakılır.
2. Türünün uygun olduğuna bakılır. Yalnız `zip`, `jpeg` ve `png` kabul edilir.
3. Dosya siteye yüklenir ve "File Uploaded!" yazısı beklenir.
4. Sitede görünen dosya adının, yüklenen dosyanın adıyla aynı olduğu doğrulanır.

Bir adım başarısız olursa o dosyanın testi hata verir ve nedeni ekrana yazılır. Diğer dosyalar denenmeye devam eder.

### Aşamaların sırası

Test sınıfları alfabetik sırayla çalışacak şekilde ayarlanmıştır (`pom.xml`). Dosya adlarının başındaki `A_` ve `B_` bu yüzden vardır: ön kontrol her zaman yüklemeden önce çalışır.

## Denenen dosyalar

İkinci aşama beş dosyayla çalışır. Son ikisi, hatalı dosyaların yakalandığını gösterir:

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
| `A_preCheckTest.java` | 1. aşama: ön kontrol |
| `B_fileUploadTest.java` | 2. aşama: yükleme testi ve denenen dosyaların listesi |
| `fileUploadHelper.java` | Bir dosyanın kontrol ve yükleme adımlarını sırayla çalıştırır, sonucu yazar |
| `fileExistenceChecker.java` | Dosyanın var olduğuna bakar |
| `fileTypeValidator.java` | Dosya türünün uygun olduğuna bakar |
| `fileUploader.java` | Dosyayı siteye yükler ve sonucu kontrol eder |
| `driverManager.java`, `testStatus.java` | Açık tarayıcıyı ve ön kontrolün sonucunu iki test arasında paylaşır |
| `Config.java` | Ayar dosyası okumak için yazılmış sınıf; testler şu an bunu kullanmaz |

## Teknolojiler

Java 17 · Selenium 4 · JUnit 4 · Maven

Proje Linux üzerinde geliştirildi; testler ChromeDriver'ı `/usr/local/bin/chromedriver` yolunda arar.
