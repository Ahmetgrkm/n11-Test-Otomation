package com.mycompany.n11.base;

import com.mycompany.n11.utils.WebDriverFactory;
import org.openqa.selenium.WebDriver;

public class BaseTest {
    protected WebDriver driver;

    protected void initDriver(String browser) {
        driver = WebDriverFactory.createDriver(browser);
    }

    protected void quit() {
        WebDriverFactory.quitDriver();
    }
}
