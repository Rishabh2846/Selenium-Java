package com.selenium.framework.api;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.BeforeClass;
import com.selenium.framework.config.ConfigReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BaseApiTest {
    protected RequestSpecification requestSpec;
    protected ResponseSpecification responseSpec;
    private static final Logger logger = LoggerFactory.getLogger(BaseApiTest.class);

    @BeforeClass
    public void setupApi() {
        logger.info("Initializing API Test configuration");
        
        requestSpec = new RequestSpecBuilder()
            .setContentType("application/json")
            .addFilter(new RequestLoggingFilter())
            .addFilter(new ResponseLoggingFilter())
            .setRelaxedHTTPSValidation() // For handling SSL certificates
            .build();

        responseSpec = new ResponseSpecBuilder()
            .expectStatusCode(200)
            .build();

        // Enable detailed logging for RestAssured
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
        
        logger.info("API Test configuration initialized successfully");
    }

    protected RequestSpecification givenConfig() {
        return RestAssured.given()
            .spec(requestSpec)
            .log().all();  // Log all request details
    }
}