package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Swag Labs giriş sayfası (https://www.saucedemo.com/). */
public class GirisSayfasi extends TemelSayfa {

    private static final By KULLANICI_ADI = By.cssSelector("[data-test='username']");
    private static final By SIFRE = By.cssSelector("[data-test='password']");
    private static final By GIRIS_BUTONU = By.cssSelector("[data-test='login-button']");
    private static final By HATA_MESAJI = By.cssSelector("[data-test='error']");

    public GirisSayfasi(WebDriver surucu) {
        super(surucu);
    }

    public GirisSayfasi ac() {
        surucu.get(ANA_ADRES);
        gorunur(GIRIS_BUTONU);
        return this;
    }

    public void girisYap(String kullaniciAdi, String sifre) {
        yaz(KULLANICI_ADI, kullaniciAdi);
        yaz(SIFRE, sifre);
        tikla(GIRIS_BUTONU);
    }

    public String hataMesaji() {
        return metin(HATA_MESAJI);
    }

    public boolean girisFormuGorunuyorMu() {
        return gorunur(GIRIS_BUTONU).isDisplayed() && gorunur(KULLANICI_ADI).isDisplayed();
    }

    /** Oturum açmadan korumalı bir sayfanın adresine doğrudan gider. */
    public void dogrudanGit(String yol) {
        surucu.get(ANA_ADRES + yol);
    }
}
