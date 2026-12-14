package steps;

import cucumber.api.java.pt.Dado;
import cucumber.api.java.pt.Então;
import cucumber.api.java.pt.Quando;
import org.openqa.selenium.By;
import pages.NewsletterPage;
import runner.RunCucumberTest;

public class NewsletterSteps extends RunCucumberTest {
    public static final String TITLE_SUCCESS = "Success";
    public static final String SUBTITLE_SUCCESS = "Thank you for your Subscribtion";

//    WebDriverChromeDriver webDriverChromeDriver = new WebDriverChromeDriver();
//    WebDriver driver = webDriverChromeDriver.chromeDriver();

//    WebDriver driver;

//    @Dado("^que estou no site da Qazando$")
//    public void que_estou_no_site_da_Qazando() {
////        String chromeDriver = "chromedriver";
////        System.setProperty("webdriver.chrome.driver", chromeDriver);
////        driver = new ChromeDriver();
//        WebDriver driver = webDriverChromeDriver.chromeDriver();
//        driver.get("https://qazando.com.br/");
//    }

    NewsletterPage newsletterPage = new NewsletterPage(driver);

    @Dado("^que estou no site da automation pratice$")
    public void que_estou_no_site_da_automation_pratice() {
        newsletterPage.accessApplication();
    }

    @Quando("^eu preencho o e-mail no campo newsletter$")
    public void eu_preencho_o_e_mail_no_campo_newsletter() throws InterruptedException {
        newsletterPage.scrollDown();
        newsletterPage.fillEmail("virginia@teste.com.br");
    }

    @Quando("^clico no botão send mail$")
    public void clico_no_botão_send_mail() {
        newsletterPage.clickSendEmailButton();
    }

    @Então("^deve aparecer a mensagem de sucesso$")
    public void deve_aparecer_a_mensagem_de_sucesso() {
        newsletterPage.successMessage(TITLE_SUCCESS, SUBTITLE_SUCCESS);
        driver.findElement(By.xpath("/html/body/div[2]/div/div[6]/button[1]")).click();
    }



}
