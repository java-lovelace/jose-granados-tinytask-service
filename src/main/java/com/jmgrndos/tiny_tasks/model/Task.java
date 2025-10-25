package com.jmgrndos.tiny_tasks.model;

import jakarta.persistence.*;
import jakarta.validation.GroupSequence;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Objects;

interface Presence {}
interface Format {}

@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name = "tasks")
@GroupSequence({Task.class, Presence.class, Format.class})
public class Task {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @NotBlank(message = "Title is required", groups = Presence.class)
    @Size(min = 3, message = "Title must be at least 3 characters long", groups = Format.class)
    @Column(name = "title")
    String title;

    @Column(name = "is_completed")
    boolean isCompleted;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return id == task.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
