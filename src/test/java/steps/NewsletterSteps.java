package steps;

import cucumber.api.java.pt.Dado;
import cucumber.api.java.pt.Então;
import cucumber.api.java.pt.Quando;
import org.openqa.selenium.By;
import pages.NewsletterPage;
import runner.RunCucumberTest;
import support.Utils;

public class NewsletterSteps extends RunCucumberTest {
    public static final String TITLE_SUCCESS = "Success";
    public static final String SUBTITLE_SUCCESS = "Thank you for your Subscribtion";


    NewsletterPage newsletterPage = new NewsletterPage();

    @Dado("^que estou no site da automation pratice$")
    public void que_estou_no_site_da_automation_pratice() {
        Utils.accessApplication();
    }

    @Quando("^eu preencho o e-mail no campo newsletter$")
    public void eu_preencho_o_e_mail_no_campo_newsletter() throws InterruptedException {
        Utils.scrollDown();
        newsletterPage.fillEmail("virginia@teste.com.br");
    }

    @Quando("^clico no botão send mail$")
    public void clico_no_botão_send_mail() {
        newsletterPage.clickSendEmailButton();
    }

    @Então("^deve aparecer a mensagem de sucesso$")
    public void deve_aparecer_a_mensagem_de_sucesso() {
        newsletterPage.successMessage(TITLE_SUCCESS, SUBTITLE_SUCCESS);
        getDriver().findElement(By.xpath("/html/body/div[2]/div/div[6]/button[1]")).click();
    }



}
