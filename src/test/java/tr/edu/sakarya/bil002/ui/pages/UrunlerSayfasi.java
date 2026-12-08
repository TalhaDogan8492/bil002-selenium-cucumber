package tr.edu.sakarya.bil002.ui.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

/** Ürün listesi (inventory.html): sıralama, sepete ekleme/çıkarma ve ürün detayına geçiş. */
public class UrunlerSayfasi extends TemelSayfa {

    private static final By BASLIK = By.cssSelector("[data-test='title']");
    private static final By URUN_KARTI = By.cssSelector("[data-test='inventory-item']");
    private static final By URUN_ADI = By.cssSelector("[data-test='inventory-item-name']");
    private static final By URUN_FIYATI = By.cssSelector("[data-test='inventory-item-price']");
    private static final By SIRALAMA = By.cssSelector("[data-test='product-sort-container']");
    private static final By AKTIF_SIRALAMA = By.cssSelector("[data-test='active-option']");

    private final UstMenu ustMenu;

    public UrunlerSayfasi(WebDriver surucu) {
        super(surucu);
        this.ustMenu = new UstMenu(surucu);
    }

    public UstMenu ustMenu() {
        return ustMenu;
    }

    public boolean yuklendiMi() {
        adresIcerene("inventory.html");
        return gorunur(BASLIK).isDisplayed();
    }

    public String baslik() {
        return metin(BASLIK);
    }

    public int urunSayisi() {
        return hepsiGorunur(URUN_KARTI).size();
    }

    public List<String> urunAdlari() {
        return hepsiGorunur(URUN_ADI).stream().map(e -> e.getText().trim()).toList();
    }

    public List<Double> urunFiyatlari() {
        return hepsiGorunur(URUN_FIYATI).stream().map(e -> fiyatOku(e.getText())).toList();
    }

    /** Sıralama ölçütünü görünen metniyle seçer (ör. "Price (low to high)"). */
    public void siralamaSec(String gorunenMetin) {
        new Select(gorunur(SIRALAMA)).selectByVisibleText(gorunenMetin);
        bekle.until(ExpectedConditions.textToBe(AKTIF_SIRALAMA, gorunenMetin));
    }

    public String urunFiyati(String urunAdi) {
        return urunKarti(urunAdi).findElement(URUN_FIYATI).getText().trim();
    }

    public void sepeteEkle(String urunAdi) {
        By ekle = By.cssSelector("[data-test='add-to-cart-" + kimlik(urunAdi) + "']");
        tikla(ekle);
        // Buton "Remove" olana kadar beklenir: ürün gerçekten sepete girmiştir.
        gorunur(By.cssSelector("[data-test='remove-" + kimlik(urunAdi) + "']"));
    }

    public void sepettenCikar(String urunAdi) {
        By cikar = By.cssSelector("[data-test='remove-" + kimlik(urunAdi) + "']");
        tikla(cikar);
        gorunur(By.cssSelector("[data-test='add-to-cart-" + kimlik(urunAdi) + "']"));
    }

    public UrunDetaySayfasi urunuAc(String urunAdi) {
        urunKarti(urunAdi).findElement(URUN_ADI).click();
        return new UrunDetaySayfasi(surucu);
    }

    private WebElement urunKarti(String urunAdi) {
        By kart = By.xpath("//div[@data-test='inventory-item'][.//div[@data-test='inventory-item-name' and normalize-space()='"
                + urunAdi + "']]");
        return gorunur(kart);
    }

    /** Swag Labs buton kimliği: ürün adı küçük harfe çevrilip boşluklar "-" yapılır. */
    private static String kimlik(String urunAdi) {
        return urunAdi.toLowerCase(java.util.Locale.ROOT).replace(' ', '-');
    }
}
