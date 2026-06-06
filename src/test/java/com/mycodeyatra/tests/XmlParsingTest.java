package com.mycodeyatra.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class XmlParsingTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "http://localhost:8080";
        RestAssured.basePath = "/api";
    }

    @Test
    public void testXmlParsing() {
        System.out.println("\n--- Executing XML Parsing Test ---");

        Response response = RestAssured.given()
                .when()
                .get("/chaos/xml")
                .then()
                .extract().response();

        // Validate the status code
        Assert.assertEquals(response.getStatusCode(), 200);

        // Print the raw XML
        System.out.println("Raw XML Response:");
        System.out.println(response.getBody().asPrettyString());

        // Extracting data using xmlPath()
        String firstUserName = response.xmlPath().getString("users.user[0].name");
        int firstUserId = response.xmlPath().getInt("users.user[0].id");

        System.out.println("Extracted User ID: " + firstUserId);
        System.out.println("Extracted User Name: " + firstUserName);

        // Assert on the extracted values
        Assert.assertEquals(firstUserName, "Alice");
        Assert.assertEquals(firstUserId, 1);
    }
}
