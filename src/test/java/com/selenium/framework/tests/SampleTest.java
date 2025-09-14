package com.selenium.framework.tests;

import com.selenium.framework.core.BaseTest;
import com.selenium.framework.utils.WebDriverUtils;
import org.openqa.selenium.By;
import org.testng.annotations.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SampleTest extends BaseTest {
    private static final Logger logger = LoggerFactory.getLogger(SampleTest.class);
    private WebDriverUtils webDriverUtils;

    @Test
    public void sampleUiTest() {
        webDriverUtils = new WebDriverUtils(driver);
        driver.get("https://practice.expandtesting.com/login");
        webDriverUtils.sendKeys(By.xpath("//input[@id='username']"), "practice");
        logger.info("Username entered successfully");
        webDriverUtils.sendKeys(By.xpath("//input[@id='password']"), "SuperSecretPassword!");
        logger.info("Password entered successfully");
        webDriverUtils.click(By.cssSelector("button[type='submit']"));
        logger.info("Login button clicked");
    }
}