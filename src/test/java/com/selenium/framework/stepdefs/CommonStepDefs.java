package com.selenium.framework.stepdefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import com.selenium.framework.core.BaseTest;
import com.selenium.framework.utils.WebDriverUtils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CommonStepDefs extends BaseTest {
    private static final Logger logger = LoggerFactory.getLogger(CommonStepDefs.class);
        private WebDriverUtils webDriverUtils;

    @Before
    public void setup() {
        super.setUp();
        webDriverUtils = new WebDriverUtils(driver);
        logger.info("WebDriverUtils initialized");
    }

    @After
    public void cleanup() {
        super.tearDown();
    }

    @Given("I am on the application homepage")
    public void iAmOnTheHomepage() {
        String baseUrl = System.getProperty("base.url", "https://practice.expandtesting.com");
        driver.get(baseUrl + "/login");
        // Wait for the page to load
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            logger.error("Sleep interrupted", e);
        }
        logger.info("Navigated to homepage: {}", baseUrl + "/login");
    }

    @When("I enter valid username and password")
    public void iEnterValidCredentials() {
        // Wait for elements to be present and visible
        webDriverUtils.waitForElementVisible(By.cssSelector("input[name='username']"));
        webDriverUtils.sendKeys(By.cssSelector("input[name='username']"), "practice");
        webDriverUtils.waitForElementVisible(By.cssSelector("input[name='password']"));
        webDriverUtils.sendKeys(By.cssSelector("input[name='password']"), "SuperSecretPassword!");
        logger.info("Entered valid username and password");
    } 
    
    @And("I click the login button" )
    public void iClickLoginButton() {
        try {
            Thread.sleep(2000);
            By loginButtonLocator = By.xpath("//button[@class='btn btn-bg btn-primary d-block w-100']");
            webDriverUtils.waitForElementVisible(loginButtonLocator);
            // Scroll the button into view
            ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", 
                driver.findElement(loginButtonLocator)
            );
            Thread.sleep(500); // Wait for scroll to complete
            webDriverUtils.click(loginButtonLocator);
            logger.info("Clicked login button");
        } catch (InterruptedException e) {
            logger.error("Sleep interrupted", e);
        }
    }

    @Then("I should be logged in successfully")
    public void iShouldBeLoggedIn() {
        webDriverUtils.waitForElementVisible(By.xpath("//b[normalize-space()='You logged into a secure area!']"));
        String successMessage = webDriverUtils.getText(By.xpath("//b[normalize-space()='You logged into a secure area!']"));
        if (successMessage.contains("You logged into a secure area!")) {
            logger.info("Login successful");
        } else {
            logger.error("Login failed");
            throw new AssertionError("Login failed");
        }
    }
}