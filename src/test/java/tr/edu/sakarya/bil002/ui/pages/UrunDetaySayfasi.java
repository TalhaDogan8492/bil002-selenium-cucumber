package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Tek bir ürünün detay sayfası (inventory-item.html?id=...). */
public class UrunDetaySayfasi extends TemelSayfa {

    private static final By AD = By.cssSelector("[data-test='inventory-item-name']");
    private static final By FIYAT = By.cssSelector("[data-test='inventory-item-price']");
    private static final By ACIKLAMA = By.cssSelector("[data-test='inventory-item-desc']");
    private static final By GERI = By.cssSelector("[data-test='back-to-products']");

    public UrunDetaySayfasi(WebDriver surucu) {
        super(surucu);
    }

    public boolean yuklendiMi() {
        adresIcerene("inventory-item.html");
        return gorunur(GERI).isDisplayed();
    }

    public String ad() {
        return metin(AD);
    }

    public String fiyat() {
        return metin(FIYAT);
    }

    public String aciklama() {
        return metin(ACIKLAMA);
    }

    public UrunlerSayfasi urunlereDon() {
        tikla(GERI);
        return new UrunlerSayfasi(surucu);
    }
}
