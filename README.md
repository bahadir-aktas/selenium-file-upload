# selenium-file-upload

Bir web sitesine dosya yükleme işlemini **Selenium** ile otomatik deneyen test projesi. Testler tarayıcıyı kendisi açar, dosyayı seçer, yükler ve sonucu kontrol eder.

Deneme için herkese açık [the-internet](https://the-internet.herokuapp.com/upload) test sitesi kullanılır.

## Nasıl çalışır?

1. **Ön kontrol:** Önce sitenin açıldığına bakılır. Site açılmıyorsa yükleme testleri boşuna çalıştırılmaz, atlanır.
2. **Dosya kontrolü:** Dosya var mı, türü uygun mu? Yalnız `zip`, `jpeg` ve `png` kabul edilir.
3. **Yükleme:** Dosya siteye yüklenir ve sitede görünen dosya adının doğru olduğu kontrol edilir.

## Denenen dosyalar

Yükleme testi beş dosyayla çalışır; son ikisi, hataların yakalandığını göstermek için bilerek seçilmiştir:

| Dosya | Beklenen sonuç |
|---|---|
| `asd upload demo test.jpeg` | Yüklenir |
| `ASD.png` | Yüklenir |
| `test.zip` | Yüklenir |
| `abc.txt` | Reddedilir: dosya türü uygun değil |
| `noexists.zip` | Reddedilir: böyle bir dosya yok |

## Çalıştırma

Java 17, Maven, Chrome ve sürümü Chrome'a uyan ChromeDriver gerekir. Testler ChromeDriver'ı `/usr/local/bin/chromedriver` yolunda arar.

```
mvn test
```

Altı testten dördü geçer (ön kontrol ve üç yükleme), reddedilen iki dosyanın testi hata verir. Bu yüzden Maven çıktısı `BUILD FAILURE` ile biter; beklenen sonuç budur.

## Teknolojiler

Java 17 · Selenium 4 · JUnit 4 · Maven

Proje Linux üzerinde geliştirildi.
