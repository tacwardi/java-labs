package edu.course.lab03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EffortPriorityPolicyTest {
    private final PriorityPolicy policy = new EffortPriorityPolicy();

    @Test
    void givesHigherPriorityToMoreEstimatedHours() {
        ProjectTask longer = new ProjectTask(TaskStatus.NEW, 8);
        ProjectTask shorter = new ProjectTask(TaskStatus.NEW, 2);

        assertTrue(policy.calculatePriority(longer) > policy.calculatePriority(shorter));
    }

    @Test
    void givesEqualPriorityForEqualHoursRegardlessOfStatus() {
        ProjectTask newTask = new ProjectTask(TaskStatus.NEW, 4);
        ProjectTask completed = new ProjectTask(TaskStatus.DONE, 4);

        assertEquals(policy.calculatePriority(newTask), policy.calculatePriority(completed));
    }
}
