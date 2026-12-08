package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.tr.Eğerki;
import io.cucumber.java.tr.Ozaman;
import tr.edu.sakarya.bil002.ui.pages.OdemeBilgiSayfasi;
import tr.edu.sakarya.bil002.ui.pages.OdemeOzetSayfasi;
import tr.edu.sakarya.bil002.ui.pages.SepetSayfasi;
import tr.edu.sakarya.bil002.ui.pages.SiparisTamamSayfasi;
import tr.edu.sakarya.bil002.ui.pages.UrunlerSayfasi;
import tr.edu.sakarya.bil002.ui.support.TestBaglami;

/** odeme.feature adımları: teslimat formu, özet tutarları ve sipariş tamamlama. */
public class OdemeAdimlari {

    /** Kuruş düzeyinde karşılaştırma toleransı. */
    private static final double TOLERANS = 0.001;

    private final TestBaglami baglam;

    public OdemeAdimlari(TestBaglami baglam) {
        this.baglam = baglam;
    }

    private OdemeBilgiSayfasi odemeyeGec() {
        SepetSayfasi sepet = new UrunlerSayfasi(baglam.surucu()).ustMenu().sepeteGit();
        assertTrue(sepet.yuklendiMi(), "Sepet sayfası açılmadı");
        OdemeBilgiSayfasi bilgi = sepet.odemeyeGec();
        assertTrue(bilgi.yuklendiMi(), "Teslimat bilgileri sayfası açılmadı");
        return bilgi;
    }

    @Eğerki("sepetten ödemeye geçip {string}, {string}, {string} bilgilerini girersem")
    public void odemeyeGecipBilgileriGirersem(String ad, String soyad, String postaKodu) {
        OdemeBilgiSayfasi bilgi = odemeyeGec();
        bilgi.bilgileriDoldur(ad, soyad, postaKodu);
        bilgi.devamEt();
    }

    @Eğerki("sepetten ödemeye geçip ödemeyi iptal edersem")
    public void odemeyiIptalEdersem() {
        odemeyeGec().iptalEt();
    }

    @Eğerki("siparişi tamamlarsam")
    public void siparisiTamamlarsam() {
        new OdemeOzetSayfasi(baglam.surucu()).siparisiBitir();
    }

    @Ozaman("ödeme özetinde sepete eklediğim ürünler listelenmeli")
    public void ozetteEklediklerimListelenmeli() {
        OdemeOzetSayfasi ozet = new OdemeOzetSayfasi(baglam.surucu());
        assertTrue(ozet.yuklendiMi(), "Ödeme özeti sayfası açılmadı");
        assertEquals(baglam.sepeteEklenenler(), ozet.urunAdlari());
    }

    @Ozaman("ara toplam ürün fiyatlarının toplamına eşit olmalı")
    public void araToplamDogruOlmali() {
        OdemeOzetSayfasi ozet = new OdemeOzetSayfasi(baglam.surucu());
        assertEquals(ozet.satirFiyatlariToplami(), ozet.araToplam(), TOLERANS);
    }

    @Ozaman("genel toplam ara toplam ile verginin toplamına eşit olmalı")
    public void genelToplamDogruOlmali() {
        OdemeOzetSayfasi ozet = new OdemeOzetSayfasi(baglam.surucu());
        assertTrue(ozet.vergi() > 0, "Vergi tutarı sıfır görünüyor");
        assertEquals(ozet.araToplam() + ozet.vergi(), ozet.genelToplam(), TOLERANS);
    }

    @Ozaman("{string} teşekkür mesajını görmeliyim")
    public void tesekkurMesajiniGormeliyim(String beklenen) {
        SiparisTamamSayfasi tamam = new SiparisTamamSayfasi(baglam.surucu());
        assertTrue(tamam.yuklendiMi(), "Sipariş tamamlandı sayfası açılmadı");
        assertEquals(beklenen, tamam.tesekkurMesaji());
    }

    @Ozaman("teslimat bilgileri sayfasında kalmalıyım")
    public void teslimatSayfasindaKalmaliyim() {
        assertTrue(new OdemeBilgiSayfasi(baglam.surucu()).yuklendiMi(),
                "Eksik bilgiyle bir sonraki adıma geçilmemeliydi");
    }

    @Ozaman("formda {string} uyarısı görünmeli")
    public void formdaUyariGorunmeli(String beklenen) {
        assertEquals(beklenen, new OdemeBilgiSayfasi(baglam.surucu()).hataMesaji());
    }

    @Ozaman("sepet sayfasına dönmeliyim")
    public void sepetSayfasinaDonmeliyim() {
        assertTrue(new SepetSayfasi(baglam.surucu()).yuklendiMi(), "Sepet sayfasına dönülmedi");
    }
}
