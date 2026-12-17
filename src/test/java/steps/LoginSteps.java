package steps;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import pages.LoginPage;
import runner.RunCucumberTest;
import support.Utils;

public class LoginSteps extends RunCucumberTest {

    public static final String MSG_INVALID_EMAIL = "E-mail inválido.";
    public static final String MSG_INVALID_PASSWORD = "Senha inválida.";
    public static final String INVALID_EMAIL = "invalid_email";
    public static final String VALID_EMAIL = "virginia@gmail.com";
    public static final String INVALID_PASSWORD = "12345";
    public static final String VALID_PASSWORD = "123456";

    LoginPage loginPage = new LoginPage();

    @Given("^that I am on the automation practice website$")
    public void that_I_am_on_the_automation_practice_website() {
        Utils.accessApplication();
    }

    @Given("^I access the login page$")
    public void i_access_the_login_page() {
        loginPage.accessLoginPage();
    }

    @Given("^I fill incorrect email$")
    public void i_fill_incorrect_email() {
        loginPage.fillEmail(INVALID_EMAIL);
    }

    @Given("^I fill email$")
    public void i_fill_email() {
        loginPage.fillEmail(VALID_EMAIL);
    }

    @Given("^I fill incorrect password$")
    public void i_fill_inccorect_password() {
        loginPage.fillPassword(INVALID_PASSWORD);
    }

    @Given("^I fill password$")
    public void i_fill_password() {
        loginPage.fillPassword(VALID_PASSWORD);
    }

    @When("^I click in Login button$")
    public void i_click_in_Login_button() throws InterruptedException {
        loginPage.submitLogin();
    }

    @Then("^I see message invalid email$")
    public void i_see_message_email_empty() {
        loginPage.errorMessage(MSG_INVALID_EMAIL);
    }

    @Then("^I see message invalid password$")
    public void i_see_message_email_password() {
        loginPage.errorMessage(MSG_INVALID_PASSWORD);
    }

    @Then("^I see success login message$")
    public void i_see_success_login_message() {
        loginPage.successMessage("Login realizado", "Olá, virginia@gmail.com");
    }

}
