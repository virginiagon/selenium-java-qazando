package pages;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import support.Utils;

import java.time.Duration;

public class NewsletterPage extends Utils {

    WebDriver driver;

    public NewsletterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillEmail(String email) {
        waitElementBePresent(By.className("form-control"));
        driver.findElement(By.className("form-control")).sendKeys(email);
    }

    public void clickSendEmailButton() {
        waitElementBePresent(By.cssSelector(".mc-form > div > button"));
        driver.findElement(By.cssSelector(".mc-form > div > button")).click();
    }

    public void successMessage(String title, String subTitle) {
        String titleSuccess = driver.findElement(By.id("swal2-title")).getText();
        String subtitleSuccess = driver.findElement(By.id("swal2-html-container")).getText();

        Assert.assertEquals("Mensagem está errada", title, titleSuccess);
        Assert.assertEquals("Mensagem está errada",subTitle, subtitleSuccess);
    }

}
