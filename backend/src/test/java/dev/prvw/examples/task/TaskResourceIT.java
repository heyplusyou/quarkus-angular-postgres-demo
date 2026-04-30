package dev.prvw.examples.task;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.is;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
class TaskResourceIT {

    @Test
    void listSeededTasks() {
        given()
                .when().get("/api/tasks")
                .then()
                .statusCode(200)
                .body("size()", greaterThanOrEqualTo(2));
    }

    @Test
    void createTask() {
        given()
                .contentType("application/json")
                .body("""
                        {
                          "title": "Verify the example"
                        }
                        """)
                .when().post("/api/tasks")
                .then()
                .statusCode(201)
                .body("title", is("Verify the example"))
                .body("done", is(false));
    }
}
