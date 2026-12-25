package edu.course.lab03;

import java.time.LocalDate;
import java.util.Objects;

public final class ProjectTask {
    private final TaskStatus status;
    private final int estimatedHours;
    private final LocalDate dueDate;

    public ProjectTask(TaskStatus status, int estimatedHours) {
        this(status, estimatedHours, null);
    }

    public ProjectTask(TaskStatus status, int estimatedHours, LocalDate dueDate) {
        this.status = Objects.requireNonNull(status, "status");
        if (estimatedHours <= 0) {
            throw new IllegalArgumentException("Estimated hours must be positive");
        }
        this.estimatedHours = estimatedHours;
        this.dueDate = dueDate;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    /** Returns the due date, or null for an unscheduled task. */
    public LocalDate getDueDate() {
        return dueDate;
    }
}
