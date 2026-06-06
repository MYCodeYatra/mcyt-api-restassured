package com.mycodeyatra.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class AuthTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "http://localhost:8080";
        RestAssured.basePath = "/api/auth";
    }

    @Test(priority = 1)
    public void testBasicAuthentication() {
        System.out.println("\n--- Executing Basic Auth Test ---");
        
        // Using built-in basic auth configuration
        Response response = RestAssured.given()
                .auth()
                .basic("admin", "admin")
                .when()
                .get("/basic")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 200);
        System.out.println("Basic Auth Response: " + response.jsonPath().getString("message"));
    }

    @Test(priority = 2)
    public void testBearerTokenAuthentication() {
        System.out.println("\n--- Executing Bearer Token Login ---");
        
        // 1. Authenticate and extract token
        Map<String, String> loginPayload = new HashMap<>();
        loginPayload.put("email", "admin@example.com");
        loginPayload.put("password", "password123");

        Response loginResponse = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(loginPayload)
                .when()
                .post("/login")
                .then()
                .extract().response();

        Assert.assertEquals(loginResponse.getStatusCode(), 200);
        String token = loginResponse.jsonPath().getString("token");
        System.out.println("Extracted Token: " + token.substring(0, 15) + "...");

        System.out.println("\n--- Accessing Protected Route with Token ---");
        
        // 2. Use the token to access a protected route
        Response profileResponse = RestAssured.given()
                .auth()
                .oauth2(token) // RestAssured uses oauth2() for Bearer tokens
                .when()
                .get("/profile")
                .then()
                .extract().response();

        Assert.assertEquals(profileResponse.getStatusCode(), 200);
        System.out.println("Profile Response: " + profileResponse.jsonPath().getString("message"));
    }
}
