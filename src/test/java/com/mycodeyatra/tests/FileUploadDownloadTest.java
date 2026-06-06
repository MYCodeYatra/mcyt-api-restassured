package com.mycodeyatra.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileUploadDownloadTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "http://localhost:8080";
        RestAssured.basePath = "/api/files";
    }

    @Test(priority = 1)
    public void testFileUpload() throws IOException {
        System.out.println("\n--- Executing File Upload Test ---");

        // 1. Create a temporary dummy file to upload
        File dummyFile = new File("test_upload.txt");
        try (FileWriter writer = new FileWriter(dummyFile)) {
            writer.write("This is a dummy file for RestAssured upload testing.");
        }

        // 2. Execute Multipart form-data upload
        Response response = RestAssured.given()
                .multiPart("file", dummyFile) // 'file' matches the expected form field in the mock API
                .when()
                .post("/upload")
                .then()
                .extract().response();

        // 3. Validate
        Assert.assertEquals(response.getStatusCode(), 200);
        System.out.println("Upload Response: " + response.jsonPath().getString("message"));
        
        // Cleanup
        if (dummyFile.exists()) {
            dummyFile.delete();
        }
    }

    @Test(priority = 2)
    public void testFileDownload() {
        System.out.println("\n--- Executing File Download Test ---");

        // Execute GET request to download
        Response response = RestAssured.given()
                .when()
                .get("/download")
                .then()
                .extract().response();

        // Validate
        Assert.assertEquals(response.getStatusCode(), 200);
        
        // Assert Content-Type is text/csv
        Assert.assertTrue(response.getContentType().contains("text/csv"));
        
        // Read file contents as a String (or byte array for binary files)
        String csvContent = response.getBody().asString();
        System.out.println("Downloaded CSV Content:\n" + csvContent);
        
        Assert.assertTrue(csvContent.contains("Alice"));
    }
}
