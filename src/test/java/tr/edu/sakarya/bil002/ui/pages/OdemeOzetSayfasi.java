package tr.edu.sakarya.bil002.ui.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Ödeme adım 2: sipariş özeti ve tutarlar (checkout-step-two.html). */
public class OdemeOzetSayfasi extends TemelSayfa {

    private static final By URUN_ADI = By.cssSelector("[data-test='inventory-item-name']");
    private static final By URUN_FIYATI = By.cssSelector("[data-test='inventory-item-price']");
    private static final By ARA_TOPLAM = By.cssSelector("[data-test='subtotal-label']");
    private static final By VERGI = By.cssSelector("[data-test='tax-label']");
    private static final By TOPLAM = By.cssSelector("[data-test='total-label']");
    private static final By BITIR = By.cssSelector("[data-test='finish']");

    public OdemeOzetSayfasi(WebDriver surucu) {
        super(surucu);
    }

    public boolean yuklendiMi() {
        adresIcerene("checkout-step-two.html");
        return gorunur(BITIR).isDisplayed();
    }

    public List<String> urunAdlari() {
        return hepsiGorunur(URUN_ADI).stream().map(e -> e.getText().trim()).toList();
    }

    /** Özetteki satır fiyatlarının toplamı. */
    public double satirFiyatlariToplami() {
        return hepsiGorunur(URUN_FIYATI).stream().mapToDouble(e -> fiyatOku(e.getText())).sum();
    }

    /** "Item total: $39.98" satırındaki tutar. */
    public double araToplam() {
        return fiyatOku(metin(ARA_TOPLAM));
    }

    public double vergi() {
        return fiyatOku(metin(VERGI));
    }

    public double genelToplam() {
        return fiyatOku(metin(TOPLAM));
    }

    public SiparisTamamSayfasi siparisiBitir() {
        tikla(BITIR);
        return new SiparisTamamSayfasi(surucu);
    }
}
