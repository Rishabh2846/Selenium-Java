package com.selenium.framework.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WebDriverUtils {
    private static final Logger logger = LoggerFactory.getLogger(WebDriverUtils.class);
    private final WebDriver driver;
    private final WebDriverWait wait;

    public WebDriverUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void waitForElementVisible(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            logger.error("Element not visible: {}", locator);
            throw e;
        }
    }

    public void click(By locator) {
        try {
            waitForElementVisible(locator);
            driver.findElement(locator).click();
            logger.debug("Clicked element: {}", locator);
        } catch (Exception e) {
            logger.error("Failed to click element: {}", locator);
            throw e;
        }
    }

    public void sendKeys(By locator, String text) {
        try {
            waitForElementVisible(locator);
            driver.findElement(locator).sendKeys(text);
            logger.debug("Sent text '{}' to element: {}", text, locator);
        } catch (Exception e) {
            logger.error("Failed to send keys to element: {}", locator);
            throw e;
        }
    }

    public String getText(By locator) {
        try {
            waitForElementVisible(locator);
            String text = driver.findElement(locator).getText();
            logger.debug("Got text '{}' from element: {}", text, locator);
            return text;
        } catch (Exception e) {
            logger.error("Failed to get text from element: {}", locator);
            throw e;
        }
    }

    public void findElement(By xpath) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findElement'");
    }
}