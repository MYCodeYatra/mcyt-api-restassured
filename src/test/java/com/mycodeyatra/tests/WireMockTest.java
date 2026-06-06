package com.mycodeyatra.tests;

import com.github.tomakehurst.wiremock.WireMockServer;
import io.restassured.RestAssured;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class WireMockTest {

    private WireMockServer wireMockServer;

    @BeforeClass
    public void setup() {
        // Start WireMock on an isolated port (e.g. 8089) so it doesn't conflict with our Node mock server
        wireMockServer = new WireMockServer(8089);
        wireMockServer.start();
        
        // Setup the RestAssured Base URI
        RestAssured.baseURI = "http://localhost:8089";

        // Stub a mock API endpoint
        wireMockServer.stubFor(get(urlEqualTo("/third-party/payment-gateway"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withStatus(200)
                        .withBody("{ \"status\": \"SUCCESS\", \"transactionId\": \"12345ABC\" }")));
    }

    @Test
    public void testMockedPaymentGateway() {
        System.out.println("\n--- Executing WireMock Test ---");

        String responseBody = RestAssured.given()
                .when()
                .get("/third-party/payment-gateway")
                .then()
                .statusCode(200)
                .extract().asString();

        System.out.println("Mocked Response Received: " + responseBody);
        Assert.assertTrue(responseBody.contains("12345ABC"));
    }

    @AfterClass
    public void teardown() {
        if (wireMockServer != null) {
            wireMockServer.stop();
        }
    }
}
