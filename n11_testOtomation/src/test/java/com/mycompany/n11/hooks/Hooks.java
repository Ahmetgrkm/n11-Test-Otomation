package com.mycompany.n11.hooks;

import com.mycompany.n11.utils.ConfigReader;
import com.mycompany.n11.utils.WebDriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

public class Hooks {
    @Before
    public void beforeScenario() {
        String browser = ConfigReader.get("browser");
        WebDriverFactory.createDriver(browser);
        WebDriver driver = WebDriverFactory.getDriver();
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(Long.parseLong(ConfigReader.get("implicit.wait"))));
        driver.manage().window().maximize();
    }

    @After
    public void afterScenario() {
        WebDriverFactory.quitDriver();
    }
}
