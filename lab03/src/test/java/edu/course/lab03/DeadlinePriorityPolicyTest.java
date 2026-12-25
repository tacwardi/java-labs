package edu.course.lab03;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DeadlinePriorityPolicyTest {
    private final LocalDate referenceDate = LocalDate.of(2026, 12, 25);
    private final PriorityPolicy policy = new DeadlinePriorityPolicy(referenceDate);

    @Test
    void ranksOverdueTasksAboveTasksDueToday() {
        ProjectTask overdue = new ProjectTask(TaskStatus.NEW, 1, referenceDate.minusDays(1));
        ProjectTask dueToday = new ProjectTask(TaskStatus.NEW, 1, referenceDate);

        assertTrue(policy.calculatePriority(overdue) > policy.calculatePriority(dueToday));
    }

    @Test
    void includesTodayAndDaySevenInTheSamePriorityGroup() {
        ProjectTask dueToday = new ProjectTask(TaskStatus.NEW, 1, referenceDate);
        ProjectTask dueInSevenDays = new ProjectTask(TaskStatus.NEW, 1, referenceDate.plusDays(7));

        assertEquals(policy.calculatePriority(dueToday), policy.calculatePriority(dueInSevenDays));
    }

    @Test
    void ranksTasksDueWithinSevenDaysAboveLaterAndUnscheduledTasks() {
        ProjectTask dueSoon = new ProjectTask(TaskStatus.NEW, 1, referenceDate.plusDays(7));
        ProjectTask dueLater = new ProjectTask(TaskStatus.NEW, 1, referenceDate.plusDays(8));
        ProjectTask unscheduled = new ProjectTask(TaskStatus.NEW, 1);

        assertTrue(policy.calculatePriority(dueSoon) > policy.calculatePriority(dueLater));
        assertTrue(policy.calculatePriority(dueLater) > policy.calculatePriority(unscheduled));
    }
}
