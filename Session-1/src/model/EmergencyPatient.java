package model;

public class EmergencyPatient extends Patient {
    private final String emergencyReason;

    public EmergencyPatient(String id, String name, int age, String reason) {
        super(id, name, age, false);
        if (reason == null || reason.isBlank()) throw new IllegalArgumentException("Emergency reason is required");
        this.emergencyReason = reason.trim();
    }

    public String getEmergencyReason() { return emergencyReason; }

    @Override
    public int calculatePriority() { return 100; }
}
