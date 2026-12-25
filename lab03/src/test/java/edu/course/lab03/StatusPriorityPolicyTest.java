package edu.course.lab03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StatusPriorityPolicyTest {
    private final PriorityPolicy policy = new StatusPriorityPolicy();

    @Test
    void ranksInProgressBeforeNewAndNewBeforeDone() {
        ProjectTask active = new ProjectTask(TaskStatus.IN_PROGRESS, 2);
        ProjectTask newTask = new ProjectTask(TaskStatus.NEW, 2);
        ProjectTask completed = new ProjectTask(TaskStatus.DONE, 2);

        assertTrue(policy.calculatePriority(active) > policy.calculatePriority(newTask));
        assertTrue(policy.calculatePriority(newTask) > policy.calculatePriority(completed));
    }

    @Test
    void givesEqualPriorityForEqualStatusRegardlessOfHours() {
        ProjectTask longer = new ProjectTask(TaskStatus.NEW, 8);
        ProjectTask shorter = new ProjectTask(TaskStatus.NEW, 2);

        assertEquals(policy.calculatePriority(longer), policy.calculatePriority(shorter));
    }
}
