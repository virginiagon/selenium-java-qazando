package pages;

import org.junit.Assert;
import org.openqa.selenium.By;
import runner.RunCucumberTest;
import support.Utils;

public class LoginPage extends RunCucumberTest {

    private final By btnLogin = By.id("btnLogin");
    private final By inputUser = By.id("user");
    private final By inputPassword = By.id("password");
    private final By messageError = By.className("invalid_input");
    private final By titleSuccess = By.id("swal2-title");
    private final By subtitleSuccess = By.id("swal2-html-container");

    public void accessLoginPage() {
        getDriver().findElement(By.className("fa-user")).click();
    }

    public void submitLogin() throws InterruptedException {
        Utils.waitElementBePresent(btnLogin);
        getDriver().findElement(btnLogin).click();
    }

    public void errorMessage(String messageExpected) {
        getDriver().findElement(messageError).isDisplayed();
        String messageActual = getDriver().findElement(messageError).getText();
        Assert.assertEquals(messageExpected, messageActual);
    }

    public void fillEmail(String email) {
        Utils.waitElementBePresent(inputUser);
        getDriver().findElement(inputUser).sendKeys(email);
    }


    public void fillPassword(String password) {
        Utils.waitElementBePresent(inputPassword);
        getDriver().findElement(inputPassword).sendKeys(password);
    }

    public void successMessage(String titleExpected, String subtitleExpected) {
        Utils.waitElementBePresent(titleSuccess);
        String titleActual = getDriver().findElement(titleSuccess).getText();
        String subtitleActual = getDriver().findElement(subtitleSuccess).getText();

        Assert.assertEquals(titleExpected, titleActual);
        Assert.assertEquals(subtitleExpected, subtitleActual);
    }
}
