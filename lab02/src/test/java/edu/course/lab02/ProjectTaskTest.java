package edu.course.lab02;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProjectTaskTest {

    @Test
    void createValidTask() {
        ProjectTask task = new ProjectTask(
                "TASK-1", "Create website",
                TaskStatus.NEW, 5);

        assertEquals("TASK-1", task.getId());
        assertEquals("Create website", task.getTitle());
        assertEquals(TaskStatus.NEW, task.getStatus());
        assertEquals(5, task.getEstimatedHours());
        assertFalse(task.isCompleted());
    }

    @Test
    void invalidId() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask(
                        null, "Task", TaskStatus.NEW, 5));

        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask(
                        "", "Task", TaskStatus.NEW, 5));

        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask(
                        "   ", "Task", TaskStatus.NEW, 5));
    }

    @Test
    void invalidTitle() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask(
                        "1", null, TaskStatus.NEW, 5));

        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask(
                        "1", "", TaskStatus.NEW, 5));

        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask(
                        "1", "   ", TaskStatus.NEW, 5));
    }

    @Test
    void invalidStatus() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask(
                        "1", "Task", null, 5));
    }

    @Test
    void invalidEstimatedHours() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask(
                        "1", "Task", TaskStatus.NEW, 0));

        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask(
                        "1", "Task", TaskStatus.NEW, -5));
    }

    @Test
    void changeStatus() {
        ProjectTask task = new ProjectTask(
                "1", "Task", TaskStatus.NEW, 5);

        task.changeStatus(TaskStatus.IN_PROGRESS);

        assertEquals(TaskStatus.IN_PROGRESS,
                task.getStatus());
        assertFalse(task.isCompleted());
    }

    @Test
    void completedTask() {
        ProjectTask task = new ProjectTask(
                "1", "Task", TaskStatus.NEW, 5);

        task.changeStatus(TaskStatus.DONE);

        assertTrue(task.isCompleted());
    }

    @Test
    void cannotChangeStatusToNull() {
        ProjectTask task = new ProjectTask(
                "1", "Task", TaskStatus.NEW, 5);

        assertThrows(IllegalArgumentException.class,
                () -> task.changeStatus(null));

        assertEquals(TaskStatus.NEW, task.getStatus());
    }

    @Test
    void increaseEstimatedHours() {
        ProjectTask task = new ProjectTask(
                "1", "Task", TaskStatus.NEW, 5);

        task.increaseEstimatedHours(3);

        assertEquals(8, task.getEstimatedHours());
    }

    @Test
    void invalidIncreaseEstimatedHours() {
        ProjectTask task = new ProjectTask(
                "1", "Task", TaskStatus.NEW, 5);

        assertThrows(IllegalArgumentException.class,
                () -> task.increaseEstimatedHours(0));

        assertThrows(IllegalArgumentException.class,
                () -> task.increaseEstimatedHours(-3));

        assertEquals(5, task.getEstimatedHours());
    }

    @Test
    void estimatedHoursOverflow() {
        ProjectTask task = new ProjectTask(
                "1", "Task", TaskStatus.NEW,
                Integer.MAX_VALUE);

        assertThrows(IllegalArgumentException.class,
                () -> task.increaseEstimatedHours(1));
    }
}