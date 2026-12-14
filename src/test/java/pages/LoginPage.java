package pages;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import support.Utils;

public class LoginPage extends Utils {

    WebDriver driver;
    private final By btnLogin = By.id("btnLogin");
    private final By inputUser = By.id("user");
    private final By inputPassword = By.id("password");
    private final By messageError = By.className("invalid_input");
    private final By titleSuccess = By.id("swal2-title");
    private final By subtitleSuccess = By.id("swal2-html-container");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void accessLoginPage() {
        driver.findElement(By.className("fa-user")).click();
    }

    public void submitLogin() throws InterruptedException {
        waitElementBePresent(btnLogin);
        driver.findElement(btnLogin).click();
    }

    public void errorMessage(String messageExpected) {
        driver.findElement(messageError).isDisplayed();
        String messageActual = driver.findElement(messageError).getText();
        Assert.assertEquals(messageExpected, messageActual);
    }

    public void fillEmail(String email) {
        waitElementBePresent(inputUser);
        driver.findElement(inputUser).sendKeys(email);
    }


    public void fillPassword(String password) {
        waitElementBePresent(inputPassword);
        driver.findElement(inputPassword).sendKeys(password);
    }

    public void successMessage(String titleExpected, String subtitleExpected) {
        waitElementBePresent(titleSuccess);
        String titleActual = driver.findElement(titleSuccess).getText();
        String subtitleActual = driver.findElement(subtitleSuccess).getText();

        Assert.assertEquals(titleExpected, titleActual);
        Assert.assertEquals(subtitleExpected, subtitleActual);
    }
}
