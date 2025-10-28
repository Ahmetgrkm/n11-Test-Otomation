package com.mycompany.n11.steps;

import com.mycompany.n11.pages.CartPage;
import com.mycompany.n11.utils.WebDriverFactory;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class CartSteps {
    private WebDriver driver = WebDriverFactory.getDriver();
    private CartPage cart = new CartPage(driver);
    private WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    @Given("I have at least one item in cart")
    public void ensure_item_in_cart() {
        driver.get("https://www.n11.com/sepet");
        if (!cart.hasItems()) {
            throw new RuntimeException("No items in cart. Add products first!");
        }
    }

    @When("I go to the cart")
    public void go_to_cart() {
        driver.get("https://www.n11.com/sepet");
        // Sepette ürünlerin yüklenmesini bekle
        wait.until(d -> cart.hasItems());
    }

    @Then("I should see items in the cart")
    public void should_see_items() {
        Assert.assertTrue(cart.hasItems(), "No items found in cart");
    }

    @When("I proceed to checkout")
    public void proceed_to_checkout() {
        cart.proceedToCheckout();
    }

    @Then("I should reach {string}")
    public void reach_checkout(String page) {
        if(page.equals("checkout page")) {
            Assert.assertTrue(driver.getCurrentUrl().contains("payment"), "Not on checkout page");
        } else if(page.equals("login/checkout step")) {
            Assert.assertTrue(driver.getCurrentUrl().contains("secim"), "Not on login/checkout step");
        } else {
            throw new IllegalArgumentException("Unknown page: " + page);
        }
    }
}
