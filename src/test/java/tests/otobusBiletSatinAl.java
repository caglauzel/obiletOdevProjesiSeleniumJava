package tests;



import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ObiletPage;
import utilities.Driver;

public class otobusBiletSatinAl {

    @Test
    public void testOtobusBiletSatinAl() throws InterruptedException {
        // 1. Siteye git
        Driver.getDriver().get("https://www.obilet.com/");

        // 2. Sayfa objesini oluştur
        ObiletPage obiletPage = new ObiletPage();

        // 3. Otobüs seç
        obiletPage.otobusSec.click();
        Thread.sleep(100);
        obiletPage.neredenSec.click();
        Thread.sleep(100);
        obiletPage.neredenSec.sendKeys("Elazığ");
        Thread.sleep(1000);
        obiletPage.neredenSec.sendKeys(Keys.ENTER);
        Thread.sleep(1000);
        obiletPage.nereyeSec.click();
        Thread.sleep(100);
        obiletPage.nereyeSec.sendKeys("İstanbul");
        Thread.sleep(1000);
        obiletPage.nereyeSec.sendKeys(Keys.ENTER);
        Thread.sleep(1000);
        obiletPage.otobusAra.click();
        Thread.sleep(1000);
        obiletPage.closeCampaignPopup.click();
        Thread.sleep(1000);
        obiletPage.koltukSec.click();
        Thread.sleep(1000);
        obiletPage.koltukNumarasiSec("21").click();
        Thread.sleep(1000);
        obiletPage.cinsiyetSec.click();
        Thread.sleep(1000);
        obiletPage.onaylaDevamEt.click();
        Thread.sleep(1000);
        obiletPage.paketSecmedenDevam.click();
        Thread.sleep(1000);



        // 4. Doğrulama (Assertion)
        String actualFiyat= obiletPage.fiyatElementi.getText();
        Thread.sleep(1000);
        String expectedFiyat = "2.000 TL";
        Thread.sleep(1000);
        Assert.assertEquals(actualFiyat, expectedFiyat, "Fiyatlar birbiriyle eşleşiyor");


        // 5. Kapat
        Driver.closeDriver();
    }
}

