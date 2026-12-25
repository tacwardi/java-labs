package edu.course.lab03;

public interface PriorityPolicy {
    /** Returns a score where higher values mean higher priority. */
    int calculatePriority(ProjectTask task);
}
