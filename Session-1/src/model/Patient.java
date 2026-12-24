package model;

import java.util.Objects;

public abstract class Patient implements Notifiable {
    private final String patientId;
    private String name;
    private int age;
    private final boolean subsidyEligible;

    protected Patient(String patientId, String name, int age, boolean subsidyEligible) {
        if (patientId == null || patientId.isBlank()) throw new IllegalArgumentException("Patient ID is required");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Patient name is required");
        if (age < 0 || age > 120) throw new IllegalArgumentException("Age must be between 0 and 120");
        this.patientId = patientId.trim();
        this.name = name.trim();
        this.age = age;
        this.subsidyEligible = subsidyEligible;
    }

    public String getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public boolean isSubsidyEligible() { return subsidyEligible; }

    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be blank");
        this.name = name.trim();
    }

    public void setAge(int age) {
        if (age < 0 || age > 120) throw new IllegalArgumentException("Invalid age");
        this.age = age;
    }

    public abstract int calculatePriority();

    @Override
    public void sendNotification(String message) {
        if (!Notifiable.isMessageValid(message)) throw new IllegalArgumentException("Message cannot be blank");
        System.out.println("Notification to " + name + ": " + message);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Patient other)) return false;
        return patientId.equals(other.patientId);
    }

    @Override
    public int hashCode() { return Objects.hash(patientId); }

    @Override
    public String toString() {
        return patientId + " - " + name + " (" + getClass().getSimpleName() + ")";
    }
}
