package com.mycodeyatra.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class GraphQLTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "http://localhost:8080";
        RestAssured.basePath = "/graphql";
    }

    @Test
    public void testGraphQLQuery() {
        System.out.println("\n--- Executing GraphQL Query Test ---");

        // GraphQL Query Payload
        String graphqlPayload = "{\n" +
                "  \"query\": \"{ users { id name email role } }\"\n" +
                "}";

        // Execute POST Request
        Response response = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(graphqlPayload)
                .when()
                .post()
                .then()
                .extract().response();

        // Validate Status Code
        Assert.assertEquals(response.getStatusCode(), 200);

        // Validate Response Payload
        System.out.println("GraphQL Response: ");
        System.out.println(response.getBody().asPrettyString());

        // Assert data exists inside the 'data' node
        Assert.assertNotNull(response.jsonPath().getList("data.users"));
        Assert.assertFalse(response.jsonPath().getList("data.users").isEmpty());
    }

    @Test
    public void testGraphQLMutation() {
        System.out.println("\n--- Executing GraphQL Mutation Test ---");

        // GraphQL Mutation Payload
        Map<String, Object> mutationPayload = new HashMap<>();
        mutationPayload.put("query", "mutation { createUser(name: \"GraphQL User\", email: \"graphql@example.com\", role: \"admin\") { id name email } }");

        Response response = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(mutationPayload)
                .when()
                .post()
                .then()
                .extract().response();

        // Validate Status Code
        Assert.assertEquals(response.getStatusCode(), 200);

        // Validate the mutated user object returned
        String createdName = response.jsonPath().getString("data.createUser.name");
        String createdEmail = response.jsonPath().getString("data.createUser.email");

        System.out.println("Created User Name: " + createdName);

        Assert.assertEquals(createdName, "GraphQL User");
        Assert.assertEquals(createdEmail, "graphql@example.com");
    }
}
