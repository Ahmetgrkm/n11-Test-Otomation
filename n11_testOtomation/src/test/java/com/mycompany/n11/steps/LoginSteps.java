package com.mycompany.n11.steps;

import com.mycompany.n11.pages.HomePage;
import com.mycompany.n11.pages.LoginPage;
import com.mycompany.n11.utils.WebDriverFactory;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginSteps {
    private WebDriver driver = WebDriverFactory.getDriver();
    private HomePage home = new HomePage(driver);
    private LoginPage login = new LoginPage(driver);

    @Given("I am on the n11 homepage")
    public void i_am_on_homepage() {
        home.goToHome("https://www.n11.com");
    }

    @When("I navigate to login page")
    public void navigate_to_login() {
        home.clickLogin();
    }

    @And("I login with valid credentials")
    public void login_with_valid_credentials() {
        login.loginWithValidCredentials();
    }

    @Then("I should be logged in")
    public void check_login_success() {
        Assert.assertTrue(login.isLoggedIn(), "Login failed, account menu not visible!");
    }
}
