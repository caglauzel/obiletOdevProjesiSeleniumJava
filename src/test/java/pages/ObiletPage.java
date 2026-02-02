package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.Driver;

import java.time.Duration;
import java.util.List;

public class ObiletPage {
    public ObiletPage() {
        // PageFactory, @FindBy notasyonlarını Driver ile bağlar
        PageFactory.initElements(Driver.getDriver(), this);

    }
    public List<WebElement> bosIkiliKoltukSec() {
        return Driver.getDriver().findElements(By.cssSelector("a.available.not-single-seat"));
    }
    // Belirli bir koltuk numarasına göre elementi döndürür
    public WebElement koltukNumarasiSec(String koltukNumarasi) {
        return Driver.getDriver().findElement(By.xpath("(//*[text()='" + koltukNumarasi + "'])[1]"));
    }

    // Cinsiyet Seçim Butonları (Örnek locatorlar - Siteye göre kontrol edilmeli)
    public By kadin = By.xpath("//div[@data-gender='female'] | //button[contains(.,'Kadın')]");
    public By erkek = By.xpath("//div[@data-gender='male'] | //button[contains(.,'Erkek')]");

    // Hata mesajı uyarısı
    public By hataMesaji = By.xpath("//*[contains(text(),'cinsiyetinize uygun değildir')]");


    @FindBy(xpath = "//*[@data-event-action=\"Bus\"]")
    public WebElement otobusSec;

    @FindBy(id = "nav-search-submit-button")
    public WebElement searchButton;

    @FindBy(xpath = "//*[@id='origin-input']")
    public WebElement neredenSec;

    @FindBy(xpath = "//*[@id='destination-input']")
    public WebElement nereyeSec;

    @FindBy(xpath = " //*[@id=\"origin\"]/div[2]/ul/li")
    public WebElement ilSec;

    @FindBy(id="search-button")
    public WebElement otobusAra;

    @FindBy(xpath = "//*[@class='show-element']") // X butonunun xPath'i (Siteye göre kontrol et)
    public WebElement closeCampaignPopup;

    @FindBy(xpath = "(//*[@class='open'])[15]")
    public WebElement koltukSec;

    @FindBy(xpath = "(//*[@type=\"button\"])[11]")
    public WebElement cinsiyetSec;

    @FindBy(xpath = "(//*[text()='Onayla ve Devam Et'])[1]")
    public WebElement onaylaDevamEt;

    @FindBy(xpath = "(//*[text()='Paket seçmeden devam et ('])[1]")
    public WebElement paketSecmedenDevam;

    @FindBy(xpath = "//*[@id='amount']")
    public WebElement fiyatElementi;


    // otel fitreleme elemntlerinin özellikleri

    @FindBy(xpath = "//*[@data-event-action='Hotel']")
    public WebElement otelSec;

    @FindBy(xpath = "//*[@id='origin-input']")
    public WebElement otelSehriSec;

    @FindBy(xpath = "//*[@id='search-button']")
    public WebElement otelAra;

    @FindBy(xpath = "//*[@id='boardItems_41']")
    public WebElement yarimPansiyonSec;

    @FindBy(xpath = "//*[@class='head-filter__btn']")
    public WebElement siralaButonu;

    @FindBy(xpath = "//*[@data-text='Fiyat (Düşükten yükseğe)']")
    public WebElement fiyatSirala;





}
