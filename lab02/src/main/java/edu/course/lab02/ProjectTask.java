package edu.course.lab02;

public class ProjectTask {
    private final String id;
    private final String title;
    private TaskStatus status;
    private int estimatedHours;

    public ProjectTask(String id, String title,
                       TaskStatus status, int estimatedHours) {

        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Id cannot be empty");
        }

        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Title cannot be empty");
        }

        if (status == null) {
            throw new IllegalArgumentException(
                    "Status cannot be null");
        }

        if (estimatedHours <= 0) {
            throw new IllegalArgumentException(
                    "Estimated hours must be positive");
        }

        this.id = id;
        this.title = title;
        this.status = status;
        this.estimatedHours = estimatedHours;
    }

    public void changeStatus(TaskStatus status) {
        if (status == null) {
            throw new IllegalArgumentException(
                    "Status cannot be null");
        }
        this.status = status;
    }

    public boolean isCompleted() {
        return status == TaskStatus.DONE;
    }

    public void increaseEstimatedHours(int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException(
                    "Hours must be positive");
        }

        if (hours > Integer.MAX_VALUE - estimatedHours) {
            throw new IllegalArgumentException(
                    "Estimated hours overflow");
        }

        estimatedHours += hours;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }
}