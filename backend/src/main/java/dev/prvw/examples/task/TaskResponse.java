package dev.prvw.examples.task;

import java.time.Instant;

public record TaskResponse(
        Long id,
        String title,
        boolean done,
        Instant createdAt
) {
    public static TaskResponse fromEntity(TaskEntity entity) {
        return new TaskResponse(entity.id, entity.title, entity.done, entity.createdAt);
    }
}
