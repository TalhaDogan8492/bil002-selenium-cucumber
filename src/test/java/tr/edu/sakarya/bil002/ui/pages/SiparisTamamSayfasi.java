package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Sipariş tamamlandı sayfası (checkout-complete.html). */
public class SiparisTamamSayfasi extends TemelSayfa {

    private static final By TESEKKUR = By.cssSelector("[data-test='complete-header']");
    private static final By ANA_SAYFAYA_DON = By.cssSelector("[data-test='back-to-products']");

    public SiparisTamamSayfasi(WebDriver surucu) {
        super(surucu);
    }

    public boolean yuklendiMi() {
        adresIcerene("checkout-complete.html");
        return gorunur(TESEKKUR).isDisplayed();
    }

    public String tesekkurMesaji() {
        return metin(TESEKKUR);
    }

    public UrunlerSayfasi urunlereDon() {
        tikla(ANA_SAYFAYA_DON);
        return new UrunlerSayfasi(surucu);
    }
}
