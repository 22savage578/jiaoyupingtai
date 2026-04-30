package com.example.questionbank.resource;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.is;

@QuarkusTest
class KnowledgePointResourceTest {

    @Test
    void shouldCreateKnowledgePoint() {
        String body = """
                {
                  "name":"函数",
                  "code":"math-func",
                  "parentId":1,
                  "description":"函数基础"
                }
                """;

        given()
                .contentType("application/json")
                .body(body)
                .when().post("/api/knowledge-points")
                .then()
                .statusCode(201)
                .body("name", is("函数"))
                .body("parentId", is(1));
    }

    @Test
    void shouldReturnKnowledgePointTree() {
        given()
                .when().get("/api/knowledge-points/tree")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0));
    }
}
