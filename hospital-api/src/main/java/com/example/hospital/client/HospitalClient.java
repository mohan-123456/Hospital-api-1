package com.example.hospital.client;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class HospitalClient {

    private static final String BASE_URL = "http://localhost:8080/patients";

    public static void main(String[] args) {
        // Add a new patient
        String patientJson = "{\n  \"name\": \"Alice\",\n  \"age\": 28,\n  \"gender\": \"Female\",\n  \"diagnosis\": \"Cold\"\n}";

        Response postResponse = RestAssured.given()
                .contentType("application/json")
                .body(patientJson)
                .post(BASE_URL);
        System.out.println("POST Response: " + postResponse.asString());

        // Get all patients
        Response getAll = RestAssured.get(BASE_URL);
        System.out.println("GET All Patients: " + getAll.asString());

        // Get a single patient by ID
        Response getById = RestAssured.get(BASE_URL + "/1");
        System.out.println("GET Patient 1: " + getById.asString());

        // Update patient
        String updatedJson = "{\n  \"name\": \"Alice Updated\",\n  \"age\": 29,\n  \"gender\": \"Female\",\n  \"diagnosis\": \"Recovered\"\n}";
        Response updateResponse = RestAssured.given()
                .contentType("application/json")
                .body(updatedJson)
                .put(BASE_URL + "/1");
        System.out.println("PUT Response: " + updateResponse.asString());

        // Delete patient
        Response deleteResponse = RestAssured.delete(BASE_URL + "/1");
        System.out.println("DELETE Response: " + deleteResponse.getStatusCode());
    }
}