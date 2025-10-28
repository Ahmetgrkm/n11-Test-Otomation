package com.mycompany.n11.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private WebDriver driver;

    // Login form elementleri
    private By emailInput = By.id("email"); // n11 email input
    private By passwordInput = By.id("password"); // n11 password input
    private By loginSubmitButton = By.cssSelector(".btnPrimary"); // giriş butonu
    private By accountMenu = By.cssSelector(".myAccount"); // login başarılıysa çıkan kullanıcı menüsü

    // Test kullanıcı bilgileri (örnek)
    private String validEmail = "exampleMail@gmail.com";
    private String validPassword = "password";

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Geçerli kullanıcı ile login işlemi
    public void loginWithValidCredentials() {
        WebElement emailBox = driver.findElement(emailInput);
        WebElement passwordBox = driver.findElement(passwordInput);

        emailBox.clear();
        emailBox.sendKeys(validEmail);

        passwordBox.clear();
        passwordBox.sendKeys(validPassword);

        driver.findElement(loginSubmitButton).click();
    }

    // Kullanıcı giriş yaptı mı kontrol et
    public boolean isLoggedIn() {
        try {
            return driver.findElement(accountMenu).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
