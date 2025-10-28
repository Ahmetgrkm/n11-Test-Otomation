package com.mycompany.n11.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By addToCartBtn = By.cssSelector(".addBasketUnify");
    private By goToCartBtn = By.cssSelector("a[data-testid='goToBasket'], a.myBasket");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void addToCart() {
        try {
            WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addBtn);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addBtn);
            System.out.println("🛒 Ürün sepete eklendi.");
        } catch (TimeoutException e) {
            System.out.println("❌ 'Sepete Ekle' butonu bulunamadı. CSS selector güncel değil olabilir.");
            throw e;
        }
    }

    public void goToCart() {
        try {
            WebElement cartBtn = wait.until(ExpectedConditions.elementToBeClickable(goToCartBtn));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", cartBtn);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cartBtn);
            System.out.println("🛍️ Sepete gidiliyor...");
        } catch (TimeoutException e) {
            System.out.println("❌ 'Sepete Git' butonu bulunamadı!");
            throw e;
        }
    }
}
