package tests;

import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ObiletPage;
import utilities.Driver;

public class otelFiltreleme {

    @Test
    public void testOtelFiltreleme() throws InterruptedException {
        // 1. Siteye git
        Driver.getDriver().get("https://www.obilet.com/");

        // 2. Sayfa objesini oluştur
        ObiletPage obiletPage = new ObiletPage();

        // 3. Otel Filtreleme
        obiletPage.otelSec.click();
        Thread.sleep(1000);
        obiletPage.otelSehriSec.click();
        Thread.sleep(1000);
        obiletPage.otelSehriSec.sendKeys("Ayvalık");
        Thread.sleep(1000);
        obiletPage.neredenSec.sendKeys(Keys.ENTER);
        Thread.sleep(1000);
        obiletPage.otelAra.click();
        Thread.sleep(1000);
        obiletPage.yarimPansiyonSec.click();
        Thread.sleep(1000);
        Assert.assertTrue(obiletPage.yarimPansiyonSec.isSelected(), "HATA: Yarım Pansiyon seçeneği işaretli değil!");
        obiletPage.siralaButonu.click();
        Thread.sleep(1000);
        obiletPage.fiyatSirala.click();
        Thread.sleep(1000);


        // 5. Kapat
        Driver.closeDriver();
    }
}
