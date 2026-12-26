package edu.course.lab03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskPrioritizerTest {

    @Test
    void effortPriorityCalculatesHours() {
        ProjectTask task = new ProjectTask(
                "1", "Website", TaskStatus.NEW, 10);

        PriorityPolicy policy = new EffortPriorityPolicy();

        assertEquals(10, policy.calculatePriority(task));
    }

    @Test
    void effortPriorityChoosesTaskWithMoreHours() {
        ProjectTask first = new ProjectTask(
                "1", "Website", TaskStatus.NEW, 10);

        ProjectTask second = new ProjectTask(
                "2", "Tests", TaskStatus.NEW, 3);

        TaskPrioritizer prioritizer =
                new TaskPrioritizer(new EffortPriorityPolicy());

        assertSame(first,
                prioritizer.chooseHigherPriority(first, second));
    }

    @Test
    void statusPriorityCalculatesAllStatuses() {
        PriorityPolicy policy = new StatusPriorityPolicy();

        ProjectTask newTask = new ProjectTask(
                "1", "Task", TaskStatus.NEW, 5);

        ProjectTask activeTask = new ProjectTask(
                "2", "Task", TaskStatus.IN_PROGRESS, 5);

        ProjectTask doneTask = new ProjectTask(
                "3", "Task", TaskStatus.DONE, 5);

        assertEquals(1, policy.calculatePriority(newTask));
        assertEquals(2, policy.calculatePriority(activeTask));
        assertEquals(0, policy.calculatePriority(doneTask));
    }

    @Test
    void statusPriorityChoosesActiveTask() {
        ProjectTask first = new ProjectTask(
                "1", "Website", TaskStatus.NEW, 10);

        ProjectTask second = new ProjectTask(
                "2", "Tests", TaskStatus.IN_PROGRESS, 3);

        TaskPrioritizer prioritizer =
                new TaskPrioritizer(new StatusPriorityPolicy());

        assertSame(second,
                prioritizer.chooseHigherPriority(first, second));
    }

    @Test
    void policiesAreReplaceable() {
        ProjectTask first = new ProjectTask(
                "1", "Website", TaskStatus.NEW, 10);

        ProjectTask second = new ProjectTask(
                "2", "Tests", TaskStatus.IN_PROGRESS, 3);

        TaskPrioritizer effortPrioritizer =
                new TaskPrioritizer(new EffortPriorityPolicy());

        TaskPrioritizer statusPrioritizer =
                new TaskPrioritizer(new StatusPriorityPolicy());

        assertSame(first, effortPrioritizer
                .chooseHigherPriority(first, second));

        assertSame(second, statusPrioritizer
                .chooseHigherPriority(first, second));
    }

    @Test
    void equalPriorityReturnsFirstTask() {
        ProjectTask first = new ProjectTask(
                "1", "Website", TaskStatus.NEW, 5);

        ProjectTask second = new ProjectTask(
                "2", "Tests", TaskStatus.NEW, 5);

        TaskPrioritizer prioritizer =
                new TaskPrioritizer(new EffortPriorityPolicy());

        assertSame(first,
                prioritizer.chooseHigherPriority(first, second));
    }

    @Test
    void rejectsNullPolicy() {
        assertThrows(IllegalArgumentException.class,
                () -> new TaskPrioritizer(null));
    }

    @Test
    void rejectsNullTask() {
        PriorityPolicy effort = new EffortPriorityPolicy();
        PriorityPolicy status = new StatusPriorityPolicy();

        assertThrows(IllegalArgumentException.class,
                () -> effort.calculatePriority(null));

        assertThrows(IllegalArgumentException.class,
                () -> status.calculatePriority(null));

        TaskPrioritizer prioritizer =
                new TaskPrioritizer(effort);

        assertThrows(IllegalArgumentException.class,
                () -> prioritizer.chooseHigherPriority(null, null));
    }

    @Test
    void tasksRemainUnchanged() {
        ProjectTask first = new ProjectTask(
                "1", "Website", TaskStatus.NEW, 10);

        ProjectTask second = new ProjectTask(
                "2", "Tests", TaskStatus.IN_PROGRESS, 3);

        TaskPrioritizer prioritizer =
                new TaskPrioritizer(new StatusPriorityPolicy());

        prioritizer.chooseHigherPriority(first, second);

        assertEquals("1", first.getId());
        assertEquals("Website", first.getTitle());
        assertEquals(TaskStatus.NEW, first.getStatus());
        assertEquals(10, first.getEstimatedHours());

        assertEquals("2", second.getId());
        assertEquals("Tests", second.getTitle());
        assertEquals(TaskStatus.IN_PROGRESS, second.getStatus());
        assertEquals(3, second.getEstimatedHours());
    }
}