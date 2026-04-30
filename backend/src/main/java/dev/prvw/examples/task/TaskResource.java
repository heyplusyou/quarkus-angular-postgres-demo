package dev.prvw.examples.task;

import java.time.Instant;
import java.util.List;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/tasks")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class TaskResource {

    @GET
    public List<TaskResponse> list() {
        return TaskEntity.<TaskEntity>listAll().stream()
                .map(TaskResponse::fromEntity)
                .toList();
    }

    @POST
    @Transactional
    public Response create(@Valid TaskCreateRequest request) {
        TaskEntity task = new TaskEntity();
        task.title = request.title().trim();
        task.done = false;
        task.createdAt = Instant.now();
        task.persist();

        return Response.status(Response.Status.CREATED)
                .entity(TaskResponse.fromEntity(task))
                .build();
    }
}
