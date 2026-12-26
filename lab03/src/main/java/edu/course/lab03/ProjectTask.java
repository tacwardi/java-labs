package edu.course.lab03;

public class ProjectTask {

    private final String id;
    private final String title;
    private final TaskStatus status;
    private final int estimatedHours;

    public ProjectTask(String id, String title,
                       TaskStatus status, int estimatedHours) {

        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Invalid id");
        }

        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Invalid title");
        }

        if (status == null) {
            throw new IllegalArgumentException(
                    "Status cannot be null");
        }

        if (estimatedHours <= 0) {
            throw new IllegalArgumentException(
                    "Hours must be positive");
        }

        this.id = id;
        this.title = title;
        this.status = status;
        this.estimatedHours = estimatedHours;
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