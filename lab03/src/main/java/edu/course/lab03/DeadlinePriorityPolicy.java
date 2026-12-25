package edu.course.lab03;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

public class DeadlinePriorityPolicy implements PriorityPolicy {
    private final LocalDate referenceDate;

    public DeadlinePriorityPolicy(LocalDate referenceDate) {
        this.referenceDate = Objects.requireNonNull(referenceDate, "referenceDate");
    }

    @Override
    public int calculatePriority(ProjectTask task) {
        LocalDate dueDate = task.getDueDate();
        if (dueDate == null) {
            return 0;
        }

        long daysUntilDue = ChronoUnit.DAYS.between(referenceDate, dueDate);
        if (daysUntilDue < 0) {
            return 3;
        }
        if (daysUntilDue <= 7) {
            return 2;
        }
        return 1;
    }
}
