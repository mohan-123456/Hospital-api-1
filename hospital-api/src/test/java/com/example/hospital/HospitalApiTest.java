package com.example.hospital;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.hamcrest.Matchers.*;

public class HospitalApiTest {

    private static final String BASE_URL = "http://localhost:8080/patients";

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = BASE_URL;
    }

    @Test
    void testAddPatient() {
        String jsonBody = "{\n  \"name\": \"John Doe\",\n  \"age\": 30,\n  \"gender\": \"Male\",\n  \"diagnosis\": \"Fever\"\n}";

        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(jsonBody)
                .when()
                .post()
                .then()
                .statusCode(200)
                .body("name", equalTo("John Doe"))
                .body("diagnosis", equalTo("Fever"));
    }

    @Test
    void testGetAllPatients() {
        RestAssured.given()
                .when()
                .get()
                .then()
                .statusCode(200)
                .body("size()", greaterThanOrEqualTo(0));
    }

    @Test
    void testGetPatientById() {
        int id = 1;
        RestAssured.given()
                .pathParam("id", id)
                .when()
                .get("/{id}")
                .then()
                .statusCode(anyOf(is(200), is(404)));
    }

    @Test
    void testUpdatePatient() {
        String updatedJson = "{\n  \"name\": \"John Updated\",\n  \"age\": 32,\n  \"gender\": \"Male\",\n  \"diagnosis\": \"Recovered\"\n}";

        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(updatedJson)
                .pathParam("id", 1)
                .when()
                .put("/{id}")
                .then()
                .statusCode(anyOf(is(200), is(404)));
    }

    @Test
    void testDeletePatient() {
        int id = 1;
        RestAssured.given()
                .pathParam("id", id)
                .when()
                .delete("/{id}")
                .then()
                .statusCode(anyOf(is(204), is(404)));
    }
}