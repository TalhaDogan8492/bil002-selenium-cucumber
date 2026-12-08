package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import io.cucumber.java.tr.Eğerki;
import io.cucumber.java.tr.Ozaman;
import tr.edu.sakarya.bil002.ui.pages.UrunDetaySayfasi;
import tr.edu.sakarya.bil002.ui.pages.UrunlerSayfasi;
import tr.edu.sakarya.bil002.ui.support.TestBaglami;

/** urun_katalogu.feature adımları: sıralama ve ürün detayı. */
public class UrunKataloguAdimlari {

    private final TestBaglami baglam;

    public UrunKataloguAdimlari(TestBaglami baglam) {
        this.baglam = baglam;
    }

    private UrunlerSayfasi urunlerSayfasi() {
        return new UrunlerSayfasi(baglam.surucu());
    }

    @Eğerki("ürünleri {string} seçeneğiyle sıralarsam")
    public void urunleriSiralarsam(String olcut) {
        urunlerSayfasi().siralamaSec(olcut);
    }

    @Eğerki("katalogda {string} ürününün fiyatını not edip ürünü açarsam")
    public void fiyatiNotEdipUrunuAcarsam(String urunAdi) {
        UrunlerSayfasi sayfa = urunlerSayfasi();
        baglam.secilenUrunFiyati(sayfa.urunFiyati(urunAdi));
        sayfa.urunuAc(urunAdi);
    }

    @Eğerki("ürünlere geri dönersem")
    public void urunlereGeriDonersem() {
        new UrunDetaySayfasi(baglam.surucu()).urunlereDon();
    }

    @Ozaman("katalogda {int} ürün listelenmeli")
    public void katalogdaUrunListelenmeli(int beklenenSayi) {
        UrunlerSayfasi sayfa = urunlerSayfasi();
        assertTrue(sayfa.yuklendiMi(), "Ürünler sayfası açık değil");
        assertEquals(beklenenSayi, sayfa.urunSayisi());
    }

    @Ozaman("ürünler {word} göre {word} sırada listelenmeli")
    public void urunlerSiradaListelenmeli(String alan, String yon) {
        UrunlerSayfasi sayfa = urunlerSayfasi();
        if ("ada".equals(alan)) {
            List<String> gorunen = sayfa.urunAdlari();
            assertEquals(sirali(gorunen, String.CASE_INSENSITIVE_ORDER, yon), gorunen,
                    "Ürün adları " + yon + " sırada değil");
        } else if ("fiyata".equals(alan)) {
            List<Double> gorunen = sayfa.urunFiyatlari();
            assertEquals(sirali(gorunen, Comparator.naturalOrder(), yon), gorunen,
                    "Ürün fiyatları " + yon + " sırada değil");
        } else {
            throw new IllegalArgumentException("Bilinmeyen sıralama alanı: " + alan);
        }
    }

    @Ozaman("detay sayfasında {string} adı ve not ettiğim fiyat görünmeli")
    public void detaySayfasindaAdVeFiyatGorunmeli(String urunAdi) {
        UrunDetaySayfasi detay = new UrunDetaySayfasi(baglam.surucu());
        assertTrue(detay.yuklendiMi(), "Ürün detay sayfası açılmadı");
        assertEquals(urunAdi, detay.ad());
        assertEquals(baglam.secilenUrunFiyati(), detay.fiyat());
        assertTrue(!detay.aciklama().isBlank(), "Ürün açıklaması boş");
    }

    private static <T> List<T> sirali(List<T> liste, Comparator<? super T> karsilastirici, String yon) {
        List<T> kopya = new ArrayList<>(liste);
        if ("artan".equals(yon)) {
            kopya.sort(karsilastirici);
        } else if ("azalan".equals(yon)) {
            kopya.sort(karsilastirici.reversed());
        } else {
            throw new IllegalArgumentException("Bilinmeyen sıralama yönü: " + yon);
        }
        return kopya;
    }
}
