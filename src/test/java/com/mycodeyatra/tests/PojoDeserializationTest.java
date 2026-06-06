package com.mycodeyatra.tests;

import com.mycodeyatra.models.User;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class PojoDeserializationTest {

    private String createdUserId;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "http://localhost:8080";
        RestAssured.basePath = "/api";
        
        // Setup: Create a user to deserialize later
        User setupUser = new User();
        setupUser.setName("POJO Tester");
        setupUser.setEmail("pojo@example.com");
        setupUser.setRole("user");

        Response response = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(setupUser)
                .when()
                .post("/users")
                .then()
                .extract().response();

        createdUserId = response.jsonPath().getString("id");
    }

    @Test
    public void testDeserializationToPojo() {
        System.out.println("\n--- Executing POJO Deserialization Test ---");

        // Execute GET request and directly deserialize the JSON response into a User object!
        User fetchedUser = RestAssured.given()
                .when()
                .get("/users/" + createdUserId)
                .then()
                .statusCode(200)
                .extract()
                .as(User.class); // Magic happens here!

        // Validate using strong typing
        System.out.println("Deserialized User ID: " + fetchedUser.getId());
        System.out.println("Deserialized User Name: " + fetchedUser.getName());

        Assert.assertEquals(fetchedUser.getId(), createdUserId);
        Assert.assertEquals(fetchedUser.getName(), "POJO Tester");
        Assert.assertEquals(fetchedUser.getEmail(), "pojo@example.com");
        Assert.assertNotNull(fetchedUser.getCreatedAt());
    }
}
