package edu.course.lab03;

public class StatusPriorityPolicy implements PriorityPolicy {

    @Override
    public int calculatePriority(ProjectTask task) {
        if (task == null) {
            throw new IllegalArgumentException(
                    "Task cannot be null");
        }

        if (task.getStatus() == TaskStatus.IN_PROGRESS) {
            return 2;
        }

        if (task.getStatus() == TaskStatus.NEW) {
            return 1;
        }

        return 0;
    }
}