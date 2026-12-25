package edu.course.lab03;

import java.util.Objects;

public class TaskPrioritizer {
    private final PriorityPolicy policy;

    public TaskPrioritizer(PriorityPolicy policy) {
        this.policy = Objects.requireNonNull(policy, "policy");
    }

    /** Returns the task with the higher score, or the first task on a tie. */
    public ProjectTask prioritize(ProjectTask first, ProjectTask second) {
        int firstPriority = policy.calculatePriority(first);
        int secondPriority = policy.calculatePriority(second);
        return firstPriority >= secondPriority ? first : second;
    }
}
