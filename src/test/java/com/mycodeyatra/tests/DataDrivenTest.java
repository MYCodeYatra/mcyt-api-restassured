package com.mycodeyatra.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class DataDrivenTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "http://localhost:8080";
        RestAssured.basePath = "/api";
    }

    // 1. Define the DataProvider
    @DataProvider(name = "userDataProvider")
    public Object[][] createUserData() {
        return new Object[][] {
            { "John Doe", "john@example.com", "admin", 201 },
            { "Jane Smith", "jane@example.com", "user", 201 },
            { "Missing Email", null, "user", 400 } // Should fail as expected by the API
        };
    }

    // 2. Consume the DataProvider
    @Test(dataProvider = "userDataProvider")
    public void testCreateUserWithMultipleData(String name, String email, String role, int expectedStatusCode) {
        System.out.println("\n--- Executing Data-Driven Test for: " + name + " ---");

        Map<String, Object> payload = new HashMap<>();
        payload.put("name", name);
        if (email != null) {
            payload.put("email", email);
        }
        payload.put("role", role);

        Response response = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post("/users")
                .then()
                .extract().response();

        // Validate that the status code matches the expected result from the DataProvider
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode);

        if (expectedStatusCode == 201) {
            System.out.println("Successfully Created User ID: " + response.jsonPath().getString("id"));
            Assert.assertEquals(response.jsonPath().getString("name"), name);
        } else {
            System.out.println("Expected Error Triggered: " + response.jsonPath().getString("error"));
            Assert.assertTrue(response.jsonPath().getString("error").contains("required"));
        }
    }
}
