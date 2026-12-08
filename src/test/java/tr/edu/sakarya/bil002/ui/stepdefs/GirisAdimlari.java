package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.tr.Diyelimki;
import io.cucumber.java.tr.Eğerki;
import io.cucumber.java.tr.Ozaman;
import tr.edu.sakarya.bil002.ui.pages.GirisSayfasi;
import tr.edu.sakarya.bil002.ui.pages.UrunlerSayfasi;
import tr.edu.sakarya.bil002.ui.support.TestBaglami;

/** giris.feature adımları. Adımlar yalnızca sayfa nesnelerinin metotlarını çağırır. */
public class GirisAdimlari {

    /** Swag Labs'in giriş sayfasında herkese açık olarak verdiği demo şifresi. */
    private static final String DEMO_SIFRESI = "secret_sauce";

    private final TestBaglami baglam;

    public GirisAdimlari(TestBaglami baglam) {
        this.baglam = baglam;
    }

    private GirisSayfasi girisSayfasi() {
        return new GirisSayfasi(baglam.surucu());
    }

    private UrunlerSayfasi urunlerSayfasi() {
        return new UrunlerSayfasi(baglam.surucu());
    }

    @Diyelimki("giriş sayfasını açtım")
    public void girisSayfasiniActim() {
        girisSayfasi().ac();
    }

    @Diyelimki("{string} olarak giriş yaptım")
    public void olarakGirisYaptim(String kullaniciAdi) {
        girisSayfasi().ac().girisYap(kullaniciAdi, DEMO_SIFRESI);
        assertTrue(urunlerSayfasi().yuklendiMi(), "Giriş sonrası ürünler sayfası açılmadı");
    }

    @Eğerki("{string} kullanıcı adı ve {string} şifresiyle giriş yaparsam")
    public void bilgileriyleGirisYaparsam(String kullaniciAdi, String sifre) {
        girisSayfasi().girisYap(kullaniciAdi, sifre);
    }

    @Eğerki("menüden çıkış yaparsam")
    public void menudenCikisYaparsam() {
        urunlerSayfasi().ustMenu().cikisYap();
    }

    @Eğerki("ürünler sayfasının adresine doğrudan gidersem")
    public void urunlerAdresineDogrudanGidersem() {
        girisSayfasi().dogrudanGit("inventory.html");
    }

    @Ozaman("ürünler sayfasına yönlendirilmeliyim")
    public void urunlerSayfasinaYonlendirilmeliyim() {
        assertTrue(urunlerSayfasi().yuklendiMi(), "Ürünler sayfası açılmadı");
    }

    @Ozaman("sayfa başlığı {string} olmalı")
    public void sayfaBasligiOlmali(String beklenen) {
        assertEquals(beklenen, urunlerSayfasi().baslik());
    }

    @Ozaman("giriş sayfasında olmalıyım")
    public void girisSayfasindaOlmaliyim() {
        GirisSayfasi sayfa = girisSayfasi();
        assertTrue(sayfa.girisFormuGorunuyorMu(), "Giriş formu görünmüyor");
        assertFalse(sayfa.gecerliAdres().contains("inventory.html"),
                "Ürünler sayfasına geçilmemesi gerekirdi: " + sayfa.gecerliAdres());
    }

    @Ozaman("{string} giriş uyarısını görmeliyim")
    public void girisUyarisiniGormeliyim(String beklenenMesaj) {
        assertEquals(beklenenMesaj, girisSayfasi().hataMesaji());
    }
}
