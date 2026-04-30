package com.example.questionbank.resource;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.is;

@QuarkusTest
class QuestionResourceTest {

    @Test
    void shouldCreateQuestion() {
        String body = """
                {
                  "title":"一次函数基础题",
                  "content":"已知 y = 2x + 1，求 x=2 时 y 的值",
                  "type":"single_choice",
                  "difficulty":"easy",
                  "score":5,
                  "answer":"5",
                  "analysis":"代入求值",
                  "status":"published"
                }
                """;

        given()
                .contentType("application/json")
                .body(body)
                .when().post("/api/questions")
                .then()
                .statusCode(201)
                .body("title", is("一次函数基础题"));
    }

    @Test
    void shouldListQuestions() {
        given()
                .when().get("/api/questions")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0));
    }

    @Test
    void shouldReturnQuestionDetail() {
        given()
                .when().get("/api/questions/1")
                .then()
                .statusCode(200)
                .body("id", is(1));
    }

    @Test
    void shouldBindKnowledgePointsToQuestion() {
        String body = """
                {
                  "knowledgePointIds":[1,2]
                }
                """;

        given()
                .contentType("application/json")
                .body(body)
                .when().post("/api/questions/1/knowledge-points")
                .then()
                .statusCode(200)
                .body("knowledgePointIds.size()", is(2));
    }
}
