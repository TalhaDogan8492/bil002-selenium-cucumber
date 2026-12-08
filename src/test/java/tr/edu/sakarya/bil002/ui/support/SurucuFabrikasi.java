package tr.edu.sakarya.bil002.ui.support;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Chrome sürücüsünü oluşturur. Sürücü ikili dosyasını Selenium Manager kendisi indirir.
 * Headless mod "-Dheadless=true" (veya "-Pheadless" profili) ile açılır.
 */
public final class SurucuFabrikasi {

    private SurucuFabrikasi() {
    }

    public static WebDriver olustur() {
        ChromeOptions secenekler = new ChromeOptions();
        if (headlessMi()) {
            secenekler.addArguments("--headless=new", "--window-size=1366,900");
        }
        secenekler.addArguments("--disable-notifications", "--no-first-run", "--lang=en-US");

        // Chrome'un parola yöneticisi demo şifresi için "parolanızı değiştirin" penceresi
        // açabiliyor; bu pencere sayfanın üstünü kapattığı için kapatılır.
        Map<String, Object> tercihler = new HashMap<>();
        tercihler.put("credentials_enable_service", false);
        tercihler.put("profile.password_manager_enabled", false);
        tercihler.put("profile.password_manager_leak_detection", false);
        secenekler.setExperimentalOption("prefs", tercihler);

        WebDriver surucu = new ChromeDriver(secenekler);
        // Örtük bekleme kapalı: tüm beklemeler sayfa sınıflarında WebDriverWait ile açıkça yapılır.
        surucu.manage().timeouts().implicitlyWait(Duration.ZERO);
        surucu.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        if (!headlessMi()) {
            surucu.manage().window().maximize();
        }
        return surucu;
    }

    private static boolean headlessMi() {
        String deger = System.getProperty("headless");
        if (deger == null || deger.isBlank() || deger.startsWith("$")) {
            // Maven dışında (IDE'den) çalıştırıldığında CI ortamında headless, yerelde görünür.
            return System.getenv("CI") != null;
        }
        return Boolean.parseBoolean(deger);
    }
}
