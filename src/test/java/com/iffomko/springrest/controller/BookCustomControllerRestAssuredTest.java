package com.iffomko.springrest.controller;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class BookCustomControllerRestAssuredTest {

    @LocalServerPort
    private int port;

    @BeforeEach
    void setUp() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
    }

    @Test
    void getBookByIdReturnsOk() {
        given()
                .basePath("/api/custom/books")
        .when()
                .get("/1")
        .then()
                .statusCode(200)
                .body("id", equalTo(1));
    }

    @Test
    void getBookByIdReturnsNotFoundForUnknownId() {
        given()
                .basePath("/api/custom/books")
        .when()
                .get("/9999")
        .then()
                .statusCode(404)
                .body("error", is("Not Found"));
    }

    @Test
    void searchBooksRejectsBlankTitle() {
        given()
                .basePath("/api/custom/books/search")
                .param("title", " ")
        .when()
                .get()
        .then()
                .statusCode(400)
                .body("error", equalTo("Bad Request"));
    }

    @Test
    void createBookReturnsOk() {
        String payload = """
                {
                  "id": 999,
                  "title": "Automated Test Book",
                  "author": "QA Bot",
                  "year": 2024,
                  "isbn": "123-456"
                }
                """;

        given()
                .basePath("/api/custom/books")
                .header("Content-Type", "application/json")
                .body(payload)
        .when()
                .post()
        .then()
                .statusCode(200)
                .body(equalTo("Book created successfully with ID: 999"));
    }
}

