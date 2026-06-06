package com.mycodeyatra.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class GetPostTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "http://localhost:8080";
        RestAssured.basePath = "/api";
    }

    @Test(priority = 1)
    public void testGetRequest() {
        System.out.println("\n--- Executing GET /users ---");
        
        Response response = RestAssured.given()
                .when()
                .get("/users")
                .then()
                .extract().response();

        System.out.println("Status Code: " + response.getStatusCode());
        Assert.assertEquals(response.getStatusCode(), 200);
        
        // Extracting total number of users from JSON
        int totalUsers = response.jsonPath().getInt("total");
        System.out.println("Total Users found: " + totalUsers);
    }

    @Test(priority = 2)
    public void testPostRequest() {
        System.out.println("\n--- Executing POST /users ---");
        
        // Creating a JSON payload using a Map
        Map<String, Object> payload = new HashMap<>();
        payload.put("name", "RestAssured Tester");
        payload.put("email", "ra.tester@example.com");
        payload.put("role", "admin");

        Response response = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post("/users")
                .then()
                .extract().response();

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody().asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 201);
        
        // Validating the inserted data
        String returnedName = response.jsonPath().getString("name");
        Assert.assertEquals(returnedName, "RestAssured Tester");
    }
}
