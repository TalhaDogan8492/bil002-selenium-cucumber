package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Ödeme adım 1: teslimat bilgileri formu (checkout-step-one.html). */
public class OdemeBilgiSayfasi extends TemelSayfa {

    private static final By AD = By.cssSelector("[data-test='firstName']");
    private static final By SOYAD = By.cssSelector("[data-test='lastName']");
    private static final By POSTA_KODU = By.cssSelector("[data-test='postalCode']");
    private static final By DEVAM = By.cssSelector("[data-test='continue']");
    private static final By IPTAL = By.cssSelector("[data-test='cancel']");
    private static final By HATA_MESAJI = By.cssSelector("[data-test='error']");

    public OdemeBilgiSayfasi(WebDriver surucu) {
        super(surucu);
    }

    public boolean yuklendiMi() {
        adresIcerene("checkout-step-one.html");
        return gorunur(DEVAM).isDisplayed();
    }

    public void bilgileriDoldur(String ad, String soyad, String postaKodu) {
        yaz(AD, ad);
        yaz(SOYAD, soyad);
        yaz(POSTA_KODU, postaKodu);
    }

    public void devamEt() {
        tikla(DEVAM);
    }

    public SepetSayfasi iptalEt() {
        tikla(IPTAL);
        return new SepetSayfasi(surucu);
    }

    public String hataMesaji() {
        return metin(HATA_MESAJI);
    }
}
