package com.mycompany.n11.steps;

import com.mycompany.n11.pages.CartPage;
import com.mycompany.n11.pages.HomePage;
import com.mycompany.n11.pages.SearchResultsPage;
import com.mycompany.n11.pages.ProductPage;
import com.mycompany.n11.utils.WebDriverFactory;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class SearchAddSteps {
    private WebDriver driver = WebDriverFactory.getDriver();
    private HomePage home = new HomePage(driver);
    private SearchResultsPage results = new SearchResultsPage(driver);
    private ProductPage product = new ProductPage(driver);
    private CartPage cart = new CartPage(driver);

    @When("I search for {string}")
    public void i_search_for(String keyword) {
        System.out.println("🔎 Ürün aranıyor: " + keyword);
        home.searchFor(keyword);
    }

    @When("I select the first product in results")
    public void select_first_product() {
        System.out.println("🛍️ İlk ürün seçiliyor...");
        results.selectFirstProduct();
    }

    @When("I add it to cart")
    public void add_to_cart() {
        System.out.println("➕ Ürün sepete ekleniyor...");
        product.addToCart();
    }

    @Then("the cart should contain at least 1 item")
    public void cart_should_contain_item() {
        System.out.println("🧺 Sepete gidiliyor ve ürün kontrol ediliyor...");
        product.goToCart();

        boolean hasItems = cart.hasItems();
        Assert.assertTrue(hasItems, "❌ Sepet boş! Ürün eklenemedi.");
        if (hasItems) {
            System.out.println("✅ Sepette en az 1 ürün bulundu!");
        }
    }
}
