package dev.prvw.examples.task;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import io.quarkus.test.TestTransaction;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;

@QuarkusTest
class TaskResourceIT {

    @Inject
    TaskResource resource;

    @Test
    @TestTransaction
    void listSeededTasks() {
        List<TaskResponse> tasks = resource.list();

        assertTrue(tasks.size() >= 2);
        assertTrue(tasks.stream().anyMatch(task -> task.title().contains("PostgreSQL")));
    }

    @Test
    @TestTransaction
    void createTask() {
        Response response = resource.create(new TaskCreateRequest("Verify the example"));

        assertEquals(201, response.getStatus());

        TaskResponse task = (TaskResponse) response.getEntity();
        assertEquals("Verify the example", task.title());
        assertFalse(task.done());
    }
}
