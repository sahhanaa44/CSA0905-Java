package model;
public interface QueueEligible {
    int calculatePriority();
    default boolean isQueueEligible() { return true; }
}
