# 🚀 RestAssured API Testing Masterclass Framework

[![RestAssured API Tests](https://github.com/mycodeyatraa/mcyt-api-restassured/actions/workflows/restassured.yml/badge.svg)](https://github.com/mycodeyatraa/mcyt-api-restassured/actions/workflows/restassured.yml)
[![Java Support](https://img.shields.io/badge/Java-17%2B-blue.svg)](https://www.oracle.com/java/)
[![RestAssured](https://img.shields.io/badge/RestAssured-5.5.0-green.svg)](https://rest-assured.io/)
[![TestNG](https://img.shields.io/badge/TestNG-7.10.2-red.svg)](https://testng.org/)

This is the official companion repository for the **MyCodeYatra RestAssured API Testing Blog Series**. It contains a production-grade, fully functional test automation framework demonstrating everything from basic GET requests to advanced Observability-Driven Testing (ODT) with OpenTelemetry and Tracetest.

---

## 🛠️ Technology Stack

This framework leverages modern, enterprise-ready testing tools:
- **Core Language:** Java 17
- **HTTP Client/Assertion:** RestAssured 5.5.0
- **Test Runner:** TestNG 7.10.2
- **Data Parsing & Validation:** Jackson & JSON Schema Validator
- **API Mocking:** WireMock Standalone
- **Reporting:** Allure Reports
- **CI/CD:** GitHub Actions
- **Observability:** OpenTelemetry (W3C Trace Contexts) & Tracetest

---

## 📚 The Blog Series

This repository maps directly to the concepts taught in our comprehensive 18-part blog series on [MyCodeYatra](https://mycodeyatra.com).

| # | Topic / Article Title | Status |
|---|----------------------|--------|
| 1 | Introduction to REST APIs & HTTP Methods | ✅ Completed |
| 2 | Setting up RestAssured with Java 21 | ✅ Completed |
| 3 | Writing your First GET/POST Request | ✅ Completed |
| 4 | Handling Query Parameters & Path Variables | ✅ Completed |
| 5 | JSON Parsing with Jackson & Gson | ✅ Completed |
| 6 | Validating Responses with Hamcrest Matchers | ✅ Completed |
| 7 | Handling Authentication (OAuth & JWT) | ✅ Completed |
| 8 | Multi-part Form Data & File Upload | ✅ Completed |
| 9 | JSON Schema Validation in RestAssured | ✅ Completed |
| 10 | Data-Driven Testing with JUnit 5 / TestNG | ✅ Completed |
| 11 | Request & Response Specification Builders | ✅ Completed |
| 12 | Creating a Custom API Framework | ✅ Completed |
| 13 | Generating Allure Reports | ✅ Completed |
| 14 | Mocking APIs with WireMock | ✅ Completed |
| 15 | RestAssured in CI/CD Pipelines | ✅ Completed |
| 16 | Introduction to Observability-Driven Testing | ✅ Completed |
| 17 | OpenTelemetry Integration with RestAssured | ✅ Completed |
| 18 | Tracetest Deep Dive with RestAssured | ✅ Completed |

---

## 🚀 How to Run Locally

### 1. Pre-requisites
- **Java Development Kit (JDK):** Version 17 or higher.
- **Maven:** Installed and configured in your system PATH.
- **NodeJS Mock Server:** (Optional) To run the health tests, start the local Mock API server (`node index.js`) from the `myct-api-test-server` repository on port `8080`.

### 2. Execution

To execute the entire TestNG suite via Maven, run:
```bash
mvn clean test
```

### 3. Viewing Allure Reports
The framework automatically attaches listeners to generate Allure results. Once the test execution finishes, you can serve the interactive HTML report by running:
```bash
allure serve target/allure-results
```

---

## 🏗️ Framework Architecture

- `src/test/java/com/mycodeyatra/tests/`: Contains the actual test classes (`GraphQLTest`, `JsonSchemaTest`, `WireMockTest`, etc.).
- `src/test/java/com/mycodeyatra/models/`: Contains the POJOs for Jackson Serialization/Deserialization.
- `src/test/resources/`: Contains the `testng.xml` suite configurations, `schema.json` validation files, and test data.
- `.github/workflows/`: Contains the CI/CD pipeline definitions for GitHub Actions.

---

**Developed with ❤️ by the MyCodeYatra Team.**
