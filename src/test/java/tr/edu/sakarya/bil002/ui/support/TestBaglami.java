package tr.edu.sakarya.bil002.ui.support;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;

/**
 * Bir senaryo boyunca adım sınıfları arasında paylaşılan durum.
 * PicoContainer her senaryo için yeni bir örnek oluşturur, bu yüzden senaryolar birbirini etkilemez.
 */
public class TestBaglami {

    private WebDriver surucu;
    private final List<String> sepeteEklenenler = new ArrayList<>();
    private String secilenUrunFiyati;

    public WebDriver surucu() {
        if (surucu == null) {
            surucu = SurucuFabrikasi.olustur();
        }
        return surucu;
    }

    public boolean surucuAcikMi() {
        return surucu != null;
    }

    public void kapat() {
        if (surucu != null) {
            surucu.quit();
            surucu = null;
        }
    }

    public List<String> sepeteEklenenler() {
        return sepeteEklenenler;
    }

    public String secilenUrunFiyati() {
        return secilenUrunFiyati;
    }

    public void secilenUrunFiyati(String fiyat) {
        this.secilenUrunFiyati = fiyat;
    }
}
