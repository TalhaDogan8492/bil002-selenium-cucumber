package tr.edu.sakarya.bil002.ui.support;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/**
 * Senaryo kancaları: başarısız senaryoda ekran görüntüsü alınır (Cucumber raporuna eklenir ve
 * target/ekran-goruntuleri altına kaydedilir), her senaryonun sonunda tarayıcı kapatılır.
 */
public class Kancalar {

    private final TestBaglami baglam;

    public Kancalar(TestBaglami baglam) {
        this.baglam = baglam;
    }

    @After(order = 1)
    public void basarisizsaEkranGoruntusu(Scenario senaryo) throws IOException {
        if (!senaryo.isFailed() || !baglam.surucuAcikMi()) {
            return;
        }
        byte[] png = ((TakesScreenshot) baglam.surucu()).getScreenshotAs(OutputType.BYTES);
        senaryo.attach(png, "image/png", senaryo.getName());

        Path klasor = Paths.get("target", "ekran-goruntuleri");
        Files.createDirectories(klasor);
        String dosyaAdi = senaryo.getName().replaceAll("[^A-Za-z0-9ğüşıöçĞÜŞİÖÇ_-]+", "_") + ".png";
        Files.write(klasor.resolve(dosyaAdi), png);
    }

    @After(order = 0)
    public void tarayiciyiKapat() {
        baglam.kapat();
    }
}
