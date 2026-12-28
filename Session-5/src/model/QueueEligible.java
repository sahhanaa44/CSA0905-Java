package model;
public interface QueueEligible {
    int calculatePriority();
    default boolean isEligibleForQueue() { return true; }
}
