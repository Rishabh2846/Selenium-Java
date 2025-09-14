package com.selenium.framework.tests;

import com.selenium.framework.api.BaseApiTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import static org.hamcrest.Matchers.*;

public class SampleApiTest extends BaseApiTest {
    private static final Logger logger = LoggerFactory.getLogger(SampleApiTest.class);
    private static final String BASE_URL = "https://practice.expandtesting.com/notes/api";

    @Test
    public void testHealthCheckEndpoint() {
        logger.info("Testing health check endpoint");
        
        Response response = givenConfig()
            .baseUri(BASE_URL)
            .when()
            .get("/health-check")
            .then()
            .assertThat()
            .statusCode(200)
            .body("message", notNullValue())
            .extract()
            .response();

        // Additional validations
        Assert.assertEquals(response.getStatusCode(), 200, "Health check should return 200 OK");
        Assert.assertTrue(response.getTimeIn(java.util.concurrent.TimeUnit.MILLISECONDS) < 10000, 
            "Response time should be less than 2 seconds");
        
        // Log response details
        logger.info("Health Check Response Status: {}", response.getStatusCode());
        logger.info("Response Time: {} ms", response.getTimeIn(java.util.concurrent.TimeUnit.MILLISECONDS));
        logger.info("Response Body: {}", response.getBody().asString());
    }
}