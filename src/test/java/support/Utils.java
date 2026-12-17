package support;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import runner.RunCucumberTest;

import java.time.Duration;

public class Utils extends RunCucumberTest {

    static Duration duration;
    public static final int SECONDS = 10;

    public static void waitElementBePresent(By element) {
        duration = Duration.ofSeconds(SECONDS);
        WebDriverWait wait = new WebDriverWait(getDriver(), duration);
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public static void scrollDown() throws InterruptedException {
        JavascriptExecutor jse = (JavascriptExecutor) getDriver();
        jse.executeScript("window.scroll(0, 11000)");
        Thread.sleep(2000);
    }

    public static void accessApplication() {
        getDriver(Browser.CHROME);
        getDriver().get("https://automationpratice.com.br/");
        waitElementBePresent(By.className("top_header_left"));
        Assert.assertTrue("Não acessou a aplicação", getDriver().findElement(By.className("top_header_left")).isDisplayed());
    }

}
