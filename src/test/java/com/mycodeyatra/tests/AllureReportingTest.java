package com.mycodeyatra.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

@Epic("Mock API Testing")
@Feature("User Management")
public class AllureReportingTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "http://localhost:8080";
        RestAssured.basePath = "/api";
        // Globally attach the AllureRestAssured filter to log all requests and responses
        RestAssured.filters(new AllureRestAssured());
    }

    @Test(description = "Verify successful fetching of users list")
    @Description("This test validates that the /users endpoint returns a 200 OK status and attaches the network payload to Allure.")
    public void testGetUsersWithAllure() {
        System.out.println("\n--- Executing Allure Reporting Test ---");
        
        Response response = executeGetUsersRequest();
        validateResponse(response, 200);
    }

    @Step("Execute GET /users request")
    private Response executeGetUsersRequest() {
        return RestAssured.given()
                .when()
                .get("/users")
                .then()
                .extract().response();
    }

    @Step("Validate that the status code is exactly {expectedStatusCode}")
    private void validateResponse(Response response, int expectedStatusCode) {
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode, "Status code mismatch!");
    }
}
