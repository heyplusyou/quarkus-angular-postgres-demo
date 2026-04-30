package dev.prvw.examples.task;

import java.time.Instant;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class TaskEntity extends PanacheEntity {

    @Column(nullable = false, length = 200)
    public String title;

    @Column(nullable = false)
    public boolean done;

    @Column(nullable = false)
    public Instant createdAt;
}
