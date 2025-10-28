package com.mycompany.n11.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By cartItems = By.cssSelector(".productGroup"); // sepetteki ürünü kontrol etmek
    private By checkoutBtn = By.id("js-buyBtn"); // ödeme sayfasına ilerlemek için

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // 10 saniyeye kadar bekle
    }

    public boolean hasItems() {
        try {
            // Explicit wait: en az bir ürün görünene kadar bekle
            wait.until(ExpectedConditions.visibilityOfElementLocated(cartItems));
            List<WebElement> items = driver.findElements(cartItems);
            System.out.println("Cart items count: " + items.size());
            return items.size() > 0;
        } catch (Exception e) {
            System.out.println("No items found in cart yet.");
            return false;
        }
    }

    public void proceedToCheckout() {
        // Checkout butonunun görünmesini bekle
        WebElement checkout = wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn));
        checkout.click();
    }
}
