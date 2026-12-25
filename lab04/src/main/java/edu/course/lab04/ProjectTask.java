package edu.course.lab04;

public class ProjectTask {

    private final String title;

    public ProjectTask(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Invalid title");
        }

        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}