package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Oturum açıldıktan sonra her sayfada bulunan üst bölüm: sepet simgesi, sepet rozeti ve
 * yan menü (çıkış). Birden çok sayfada tekrar kullanılan bir bileşen olduğu için ayrı sınıftır.
 */
public class UstMenu extends TemelSayfa {

    private static final By SEPET_SIMGESI = By.cssSelector("[data-test='shopping-cart-link']");
    private static final By SEPET_ROZETI = By.cssSelector("[data-test='shopping-cart-badge']");
    private static final By MENU_BUTONU = By.id("react-burger-menu-btn");
    private static final By CIKIS = By.cssSelector("[data-test='logout-sidebar-link']");

    public UstMenu(WebDriver surucu) {
        super(surucu);
    }

    /** Sepet rozetindeki sayı; rozet yoksa (sepet boşsa) 0. */
    public int sepetRozeti() {
        gorunur(SEPET_SIMGESI);
        return varMi(SEPET_ROZETI) ? Integer.parseInt(metin(SEPET_ROZETI)) : 0;
    }

    public boolean sepetRozetiGorunuyorMu() {
        gorunur(SEPET_SIMGESI);
        return varMi(SEPET_ROZETI);
    }

    public SepetSayfasi sepeteGit() {
        tikla(SEPET_SIMGESI);
        return new SepetSayfasi(surucu);
    }

    public void cikisYap() {
        tikla(MENU_BUTONU);
        // Yan menü kayarak açılır; bağlantı tıklanabilir olana kadar beklenir.
        tikla(CIKIS);
        adresIcerene("saucedemo.com");
    }
}
