package com.mycompany.n11.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public class WebDriverFactory {
    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public static WebDriver createDriver(String browser) {
        if (tlDriver.get() != null) return tlDriver.get();

        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions opts = new ChromeOptions();
                opts.addArguments("--no-sandbox");
                opts.addArguments("--disable-dev-shm-usage");
                opts.addArguments("--remote-allow-origins=*");
                opts.addArguments("--start-maximized");
                tlDriver.set(new org.openqa.selenium.chrome.ChromeDriver(opts));
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions fopts = new FirefoxOptions();
                tlDriver.set(new org.openqa.selenium.firefox.FirefoxDriver(fopts));
                break;
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
        return tlDriver.get();
    }

    public static WebDriver getDriver() {
        return tlDriver.get();
    }

    public static void quitDriver() {
        if (tlDriver.get() != null) {
            tlDriver.get().quit();
            tlDriver.remove();
        }
    }
}
