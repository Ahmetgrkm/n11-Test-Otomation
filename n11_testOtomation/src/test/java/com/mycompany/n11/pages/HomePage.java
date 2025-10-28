package com.mycompany.n11.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {
    private WebDriver driver;
    private By loginButton = By.cssSelector(".btnSignIn");
    private By searchBox = By.cssSelector("div.searchBoxWrap input#searchData");
    private By searchButton = By.cssSelector(".iconsSearch");

    public HomePage(WebDriver driver) { this.driver = driver; }

    public void goToHome(String baseUrl) { driver.get(baseUrl); }


    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public void searchFor(String keyword) {
        WebElement box = driver.findElement(searchBox);
        box.clear();
        box.sendKeys(keyword);
        driver.findElement(searchButton).click();
    }
}
