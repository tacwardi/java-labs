package edu.course.lab03;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;

class TaskPrioritizerTest {
    @Test
    void changingThePolicyChangesTheChoiceForTheSameTasks() {
        ProjectTask longer = new ProjectTask(TaskStatus.NEW, 8);
        ProjectTask active = new ProjectTask(TaskStatus.IN_PROGRESS, 2);
        TaskPrioritizer byEffort = new TaskPrioritizer(new EffortPriorityPolicy());
        TaskPrioritizer byStatus = new TaskPrioritizer(new StatusPriorityPolicy());

        assertSame(longer, byEffort.prioritize(longer, active));
        assertSame(active, byStatus.prioritize(longer, active));
    }

    @Test
    void keepsTheFirstTaskWhenPrioritiesAreEqual() {
        ProjectTask first = new ProjectTask(TaskStatus.DONE, 2);
        ProjectTask second = new ProjectTask(TaskStatus.NEW, 2);
        TaskPrioritizer prioritizer = new TaskPrioritizer(new EffortPriorityPolicy());

        assertSame(first, prioritizer.prioritize(first, second));
    }

    @Test
    void acceptsTheDeadlinePolicyThroughTheSameConstructor() {
        LocalDate today = LocalDate.of(2026, 12, 25);
        ProjectTask unscheduled = new ProjectTask(TaskStatus.IN_PROGRESS, 8);
        ProjectTask dueToday = new ProjectTask(TaskStatus.NEW, 2, today);
        TaskPrioritizer prioritizer = new TaskPrioritizer(new DeadlinePriorityPolicy(today));

        assertSame(dueToday, prioritizer.prioritize(unscheduled, dueToday));
    }
}
