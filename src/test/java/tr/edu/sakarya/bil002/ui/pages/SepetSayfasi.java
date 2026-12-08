package tr.edu.sakarya.bil002.ui.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Sepet sayfası (cart.html). */
public class SepetSayfasi extends TemelSayfa {

    private static final By BASLIK = By.cssSelector("[data-test='title']");
    private static final By SEPET_SATIRI = By.cssSelector("[data-test='inventory-item']");
    private static final By URUN_ADI = By.cssSelector("[data-test='inventory-item-name']");
    private static final By ODEME = By.cssSelector("[data-test='checkout']");
    private static final By ALISVERISE_DEVAM = By.cssSelector("[data-test='continue-shopping']");

    public SepetSayfasi(WebDriver surucu) {
        super(surucu);
    }

    public boolean yuklendiMi() {
        adresIcerene("cart.html");
        return gorunur(ODEME).isDisplayed();
    }

    public String baslik() {
        return metin(BASLIK);
    }

    /** Sepetteki ürün adları; sepet boşsa boş liste. */
    public List<String> urunAdlari() {
        gorunur(ODEME);
        if (!varMi(SEPET_SATIRI)) {
            return List.of();
        }
        return hepsiGorunur(URUN_ADI).stream().map(e -> e.getText().trim()).toList();
    }

    public OdemeBilgiSayfasi odemeyeGec() {
        tikla(ODEME);
        return new OdemeBilgiSayfasi(surucu);
    }

    public UrunlerSayfasi alisveriseDevam() {
        tikla(ALISVERISE_DEVAM);
        return new UrunlerSayfasi(surucu);
    }
}
