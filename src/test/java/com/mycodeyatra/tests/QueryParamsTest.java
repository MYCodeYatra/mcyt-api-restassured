package com.mycodeyatra.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

public class QueryParamsTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "http://localhost:8080";
        RestAssured.basePath = "/api";
    }

    @Test(priority = 1)
    public void testQueryParameters() {
        System.out.println("\n--- Executing GET /users with Query Params ---");
        
        // Using queryParam() to build dynamic URLs
        Response response = RestAssured.given()
                .queryParam("page", 1)
                .queryParam("limit", 3)
                .when()
                .get("/users")
                .then()
                .extract().response();

        System.out.println("Status Code: " + response.getStatusCode());
        
        // Extract the list of data items
        List<Object> userList = response.jsonPath().getList("data");
        System.out.println("Number of users returned: " + userList.size());
        
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(userList.size(), 3, "Pagination limit did not work!");
    }

    @Test(priority = 2)
    public void testPathVariables() {
        System.out.println("\n--- Executing GET /users/{id} with Path Variable ---");
        
        // First, fetch the first user to get a valid ID
        Response allUsers = RestAssured.given()
                .queryParam("limit", 1)
                .when()
                .get("/users")
                .then()
                .extract().response();
                
        String targetId = allUsers.jsonPath().getString("data[0].id");
        String targetName = allUsers.jsonPath().getString("data[0].name");

        // Now, use pathParam() to fetch that specific user safely
        Response userResponse = RestAssured.given()
                .pathParam("userId", targetId)
                .when()
                .get("/users/{userId}")
                .then()
                .extract().response();

        System.out.println("Status Code: " + userResponse.getStatusCode());
        System.out.println("Returned Name: " + userResponse.jsonPath().getString("name"));

        Assert.assertEquals(userResponse.getStatusCode(), 200);
        Assert.assertEquals(userResponse.jsonPath().getString("name"), targetName);
    }
}
