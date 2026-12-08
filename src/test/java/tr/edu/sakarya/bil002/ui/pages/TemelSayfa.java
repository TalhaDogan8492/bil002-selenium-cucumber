package tr.edu.sakarya.bil002.ui.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Tüm sayfa sınıflarının ortak tabanı. Öğelere her erişim WebDriverWait + ExpectedConditions
 * ile açıkça beklenir; Thread.sleep ve örtük bekleme kullanılmaz.
 */
public abstract class TemelSayfa {

    protected static final String ANA_ADRES = "https://www.saucedemo.com/";
    private static final Duration ZAMAN_ASIMI = Duration.ofSeconds(10);

    protected final WebDriver surucu;
    protected final WebDriverWait bekle;

    protected TemelSayfa(WebDriver surucu) {
        this.surucu = surucu;
        this.bekle = new WebDriverWait(surucu, ZAMAN_ASIMI);
    }

    protected WebElement gorunur(By konum) {
        return bekle.until(ExpectedConditions.visibilityOfElementLocated(konum));
    }

    protected List<WebElement> hepsiGorunur(By konum) {
        return bekle.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(konum));
    }

    protected void tikla(By konum) {
        bekle.until(ExpectedConditions.elementToBeClickable(konum)).click();
    }

    protected void yaz(By konum, String metin) {
        WebElement alan = gorunur(konum);
        alan.clear();
        if (metin != null && !metin.isEmpty()) {
            alan.sendKeys(metin);
        }
    }

    protected String metin(By konum) {
        return gorunur(konum).getText().trim();
    }

    /** Öğe sayfada var mı (beklemeden, anlık kontrol). */
    protected boolean varMi(By konum) {
        return !surucu.findElements(konum).isEmpty();
    }

    protected void adresIcerene(String parca) {
        bekle.until(ExpectedConditions.urlContains(parca));
    }

    public String gecerliAdres() {
        return surucu.getCurrentUrl();
    }

    /** "$29.99" biçimindeki fiyat metnini sayıya çevirir. */
    protected static double fiyatOku(String fiyatMetni) {
        return Double.parseDouble(fiyatMetni.replaceAll("[^0-9.]", ""));
    }
}
