package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import io.cucumber.java.tr.Diyelimki;
import io.cucumber.java.tr.Eğerki;
import io.cucumber.java.tr.Ozaman;
import tr.edu.sakarya.bil002.ui.pages.SepetSayfasi;
import tr.edu.sakarya.bil002.ui.pages.UrunlerSayfasi;
import tr.edu.sakarya.bil002.ui.support.TestBaglami;

/** sepet.feature adımları; sepet rozeti ve sepet içeriği adımlarını ödeme senaryoları da kullanır. */
public class SepetAdimlari {

    private final TestBaglami baglam;

    public SepetAdimlari(TestBaglami baglam) {
        this.baglam = baglam;
    }

    private UrunlerSayfasi urunlerSayfasi() {
        return new UrunlerSayfasi(baglam.surucu());
    }

    @Eğerki("şu ürünleri sepete eklersem:")
    public void suUrunleriSepeteEklersem(List<String> urunler) {
        sepeteEkle(urunler);
    }

    @Diyelimki("sepetimde şu ürünler var:")
    public void sepetimdeSuUrunlerVar(List<String> urunler) {
        sepeteEkle(urunler);
        assertEquals(urunler.size(), urunlerSayfasi().ustMenu().sepetRozeti());
    }

    @Eğerki("{string} ürününü sepetten çıkarırsam")
    public void urunuSepettenCikarirsam(String urunAdi) {
        urunlerSayfasi().sepettenCikar(urunAdi);
        baglam.sepeteEklenenler().remove(urunAdi);
    }

    @Eğerki("sepete gidip alışverişe devam edersem")
    public void sepeteGidipAlisveriseDevamEdersem() {
        SepetSayfasi sepet = urunlerSayfasi().ustMenu().sepeteGit();
        assertTrue(sepet.yuklendiMi(), "Sepet sayfası açılmadı");
        sepet.alisveriseDevam();
    }

    @Ozaman("sepet rozetinde {int} görünmeli")
    public void sepetRozetindeGorunmeli(int beklenen) {
        assertEquals(beklenen, urunlerSayfasi().ustMenu().sepetRozeti());
    }

    @Ozaman("sepet rozeti görünmemeli")
    public void sepetRozetiGorunmemeli() {
        assertFalse(urunlerSayfasi().ustMenu().sepetRozetiGorunuyorMu(), "Sepet boşken rozet görünüyor");
    }

    @Ozaman("sepet sayfasında yalnızca eklediğim ürünler listelenmeli")
    public void sepetteYalnizcaEklediklerim() {
        SepetSayfasi sepet = sepetSayfasinaGec();
        assertEquals(baglam.sepeteEklenenler(), sepet.urunAdlari());
    }

    @Ozaman("sepet sayfası boş olmalı")
    public void sepetSayfasiBosOlmali() {
        SepetSayfasi sepet = sepetSayfasinaGec();
        assertTrue(sepet.urunAdlari().isEmpty(), "Sepette ürün kaldı: " + sepet.urunAdlari());
    }

    private void sepeteEkle(List<String> urunler) {
        UrunlerSayfasi sayfa = urunlerSayfasi();
        for (String urun : urunler) {
            sayfa.sepeteEkle(urun);
            baglam.sepeteEklenenler().add(urun);
        }
    }

    /** Zaten sepet sayfasındaysa orada kalır, değilse üstteki sepet simgesinden gider. */
    private SepetSayfasi sepetSayfasinaGec() {
        SepetSayfasi sepet = new SepetSayfasi(baglam.surucu());
        if (!sepet.gecerliAdres().contains("cart.html")) {
            sepet = urunlerSayfasi().ustMenu().sepeteGit();
        }
        assertTrue(sepet.yuklendiMi(), "Sepet sayfası açılmadı");
        return sepet;
    }
}
