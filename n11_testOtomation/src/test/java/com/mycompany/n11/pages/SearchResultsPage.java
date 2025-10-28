package com.mycompany.n11.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class SearchResultsPage {
    private WebDriver driver;
    private By productCards = By.cssSelector("#p-682051803"); // örnek
    private By productTitle = By.xpath("//h3[contains(text(),'HP ProOne 240 G10 A1')]");


    public SearchResultsPage(WebDriver driver) { this.driver = driver; }

    public void selectFirstProduct() {
        List<WebElement> cards = driver.findElements(productCards);
        if (cards.isEmpty()) throw new RuntimeException("No products found");
        cards.get(0).click();
    }
}
