package pages;

import org.junit.Assert;
import org.openqa.selenium.By;
import runner.RunCucumberTest;
import support.Utils;

public class NewsletterPage extends RunCucumberTest {

    public void fillEmail(String email) {
        Utils.waitElementBePresent(By.className("form-control"));
        getDriver().findElement(By.className("form-control")).sendKeys(email);
    }

    public void clickSendEmailButton() {
        Utils.waitElementBePresent(By.cssSelector(".mc-form > div > button"));
        getDriver().findElement(By.cssSelector(".mc-form > div > button")).click();
    }

    public void successMessage(String title, String subTitle) {
        String titleSuccess = getDriver().findElement(By.id("swal2-title")).getText();
        String subtitleSuccess = getDriver().findElement(By.id("swal2-html-container")).getText();

        Assert.assertEquals("Mensagem está errada", title, titleSuccess);
        Assert.assertEquals("Mensagem está errada",subTitle, subtitleSuccess);
    }

}
