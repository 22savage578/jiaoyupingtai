package com.example.questionbank.resource;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;

@QuarkusTest
class PaperResourceTest {

    @Test
    void shouldComposePaper() {
        String body = """
                {
                  "name":"函数基础卷",
                  "knowledgePointIds":[2],
                  "questionType":"single_choice",
                  "questionCount":2,
                  "totalScore":10
                }
                """;

        given()
                .contentType("application/json")
                .body(body)
                .when().post("/api/papers/compose")
                .then()
                .statusCode(200)
                .body("name", is("函数基础卷"))
                .body("questions.size()", is(2))
                .body("totalScore", is(10));
    }

    @Test
    void shouldReturnDemoPaperRecords() {
        given()
                .when().get("/api/papers/demo")
                .then()
                .statusCode(200);
    }
}
