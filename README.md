# BIL002 Kısım 2 — Selenium + Cucumber ile Web Otomasyonu

[![UI Testleri](https://github.com/TalhaDogan8492/bil002-selenium-cucumber/actions/workflows/ui-testleri.yml/badge.svg)](https://github.com/TalhaDogan8492/bil002-selenium-cucumber/actions/workflows/ui-testleri.yml)

**Öğrenci:** Muhammed Talha Doğan — 24010903090
**Kısım 1 reposu:** https://github.com/TalhaDogan8492/bil002-bankaccount

Swag Labs demo mağazasının web arayüzü, gerçek bir Chrome tarayıcısı sürülerek uçtan uca test edilir.
Senaryolar Türkçe Gherkin ile yazılmıştır (`# language: tr`). Sayfa erişimi Page Object Model ile
düzenlenmiştir. Tüm beklemeler `WebDriverWait` ile açıkça yapılır.

## Test edilen uygulama

**https://www.saucedemo.com** (Swag Labs)

Neden bu site seçildi:

- Otomasyon pratiği için yayınlanmış, herkese açık ve kararlı bir demo mağaza.
- Giriş, katalog, sepet ve çok adımlı ödeme gibi birbirine bağlı sayfalar sunuyor. Bu sayede tek bir
  akış uçtan uca sınanabiliyor.
- Öğelerde `data-test` öznitelikleri var. Locator'lar görünüm değişikliklerine karşı dayanıklı oluyor.
- CAPTCHA, 2FA ya da gerçek ödeme yok. Yalnızca sitenin giriş sayfasında yayımladığı demo
  kullanıcıları (`standard_user`, `locked_out_user`) kullanılır.

## Test edilen akışlar

| Feature dosyası | Sayfalar | Senaryo | Pozitif / Negatif | Scenario Outline |
|---|---|---|---|---|
| `giris.feature` | Giriş, Ürünler | 3 (Outline 4 örnek → 6 koşu) | 2 pozitif, 1 negatif (4 örnek) | ✔ hatalı girişler |
| `urun_katalogu.feature` | Ürünler, Ürün detayı | 2 (Outline 4 örnek → 5 koşu) | pozitif | ✔ 4 sıralama ölçütü |
| `sepet.feature` | Ürünler, Sepet | 4 | pozitif | — |
| `odeme.feature` | Sepet, Ödeme bilgisi, Özet, Tamamlandı | 3 (Outline 3 örnek → 5 koşu) | 2 pozitif, 1 negatif (3 örnek) | ✔ eksik teslimat bilgisi |
| **Toplam** | 7 sayfa | **12 senaryo, 20 koşu** | | **3 Outline** |

## Proje yapısı

```
src/test/
├── java/tr/edu/sakarya/bil002/ui/
│   ├── pages/        Page Object sınıfları (locator'lar yalnızca burada)
│   │   ├── TemelSayfa.java          ortak WebDriverWait yardımcıları
│   │   ├── GirisSayfasi.java        giriş formu ve hata mesajı
│   │   ├── UrunlerSayfasi.java      katalog, sıralama, sepete ekle/çıkar
│   │   ├── UrunDetaySayfasi.java    tek ürün sayfası
│   │   ├── UstMenu.java             sepet simgesi/rozeti ve çıkış menüsü
│   │   ├── SepetSayfasi.java        sepet içeriği
│   │   ├── OdemeBilgiSayfasi.java   teslimat bilgileri formu
│   │   ├── OdemeOzetSayfasi.java    ara toplam, vergi, genel toplam
│   │   └── SiparisTamamSayfasi.java teşekkür ekranı
│   ├── stepdefs/     Gherkin adım tanımları (yalnızca page metotlarını çağırır)
│   ├── support/      sürücü fabrikası, senaryo bağlamı, @After kancaları
│   └── runner/       CucumberTestRunner (@Suite + @SelectClasspathResource("features"))
└── resources/
    ├── features/     4 adet .feature dosyası
    └── junit-platform.properties   glue paketi ve rapor eklentileri
```

## Gereksinimler

- Java 17 ve Maven 3.9+
- Google Chrome (sürücüyü Selenium Manager kendisi indirir, elle kurulum gerekmez)

## Çalıştırma

```bash
mvn test               # Chrome penceresi görünür
mvn test -Pheadless    # pencere açmadan (CI'da kullanılan mod)
```

Tek bir feature dosyasını çalıştırmak için:

```bash
mvn test -Dcucumber.features=classpath:features/odeme.feature
```

## Çıktılar

- **Cucumber HTML raporu:** `target/cucumber-rapor/cucumber.html` (son koşunun kopyası:
  [`docs/cucumber-rapor.html`](docs/cucumber-rapor.html))
- **Başarısız senaryoda ekran görüntüsü:** `@After` kancası görüntüyü rapora ekler ve
  `target/ekran-goruntuleri/` altına kaydeder.
- **Son `mvn test` çıktısı:** [`docs/mvn-test-ciktisi.txt`](docs/mvn-test-ciktisi.txt)
- **GitHub Actions:** her push'ta senaryolar headless Chrome ile koşar ve HTML rapor artefakt
  olarak yüklenir.

![Cucumber raporu](docs/img/cucumber-rapor.png)

## Tasarım notları

- **Bekleme stratejisi:** Örtük bekleme sıfırdır. `TemelSayfa` içindeki yardımcılar her erişimde
  `WebDriverWait` + `ExpectedConditions` kullanır (`visibilityOfElementLocated`,
  `elementToBeClickable`, `urlContains`, `textToBe`). Sepete ekleme işleminden sonra buton
  "Remove" olana kadar beklenir. Sıralama seçildikten sonra etkin seçenek metni değişene kadar
  beklenir. Kodda `Thread.sleep` yoktur.
- **Senaryolar arası bağımsızlık:** Her senaryo yeni bir tarayıcı açar (PicoContainer ile senaryo
  başına yeni `TestBaglami`) ve sonunda kapatır. Swag Labs sepeti tarayıcı deposunda tuttuğu için
  senaryolar birbirinin sepetini görmez.
- **Chrome parola uyarısı:** Chrome, demo şifresi için "parola sızıntısı" penceresi açıp sayfayı
  kapatabiliyor. Bu yüzden sürücü fabrikasında parola yöneticisi kapatılır.
