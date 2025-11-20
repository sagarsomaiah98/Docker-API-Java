package org.example;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ApiTests {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://reqres.in/api"; // Free public API
    }

    // 1. GET Request Test
    @Test
    public void testGetUsers() {
        given()
                .header("x-api-key", "reqres-free-v1")
                .when()
                .get("/users?page=2")
                .then()
                .statusCode(200)
                .body("page", equalTo(2))
                .body("data", not(empty()));
    }

    // 2. POST Request Test
    @Test
    public void testCreateUser() {
        String requestBody = "{\n" +
                "  \"name\": \"Som\",\n" +
                "  \"job\": \"QA Engineer\"\n" +
                "}";

        given()
                .header("x-api-key", "reqres-free-v1")
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/users")
                .then()
                .statusCode(201)
                .body("name", equalTo("Som"))
                .body("job", equalTo("QA Engineer"));
    }

    // 3. PUT Request Test
    @Test
    public void testUpdateUser() {
        String requestBody = "{\n" +
                "  \"name\": \"Som Updated\",\n" +
                "  \"job\": \"Senior QA Engineer\"\n" +
                "}";

        given()
                .header("x-api-key", "reqres-free-v1")
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .put("/users/2")
                .then()
                .statusCode(200)
                .body("name", equalTo("Som Updated"))
                .body("job", equalTo("Senior QA Engineer"));
    }

    // 4. DELETE Request Test
    @Test
    public void testDeleteUser() {
        given()
                .header("x-api-key", "reqres-free-v1")
                .when()
                .delete("/users/2")
                .then()
                .statusCode(204); // No content expected
    }
}
