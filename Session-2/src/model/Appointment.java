package model;

import java.time.LocalDateTime;

public class Appointment {
    public enum Mode { IN_PERSON, TELECONSULTATION }

    private final String token;
    private final Patient patient;
    private final Doctor doctor;
    private final LocalDateTime dateTime;
    private final Mode mode;
    private boolean completed;

    public Appointment(String token, Patient patient, Doctor doctor, LocalDateTime dateTime) {
        this(token, patient, doctor, dateTime, Mode.IN_PERSON);
    }

    public Appointment(String token, Patient patient, Doctor doctor, LocalDateTime dateTime, Mode mode) {
        if (token == null || token.isBlank()) throw new IllegalArgumentException("Token is required");
        if (patient == null || doctor == null || dateTime == null || mode == null)
            throw new IllegalArgumentException("Appointment details cannot be null");
        this.token = token;
        this.patient = patient;
        this.doctor = doctor;
        this.dateTime = dateTime;
        this.mode = mode;
        this.completed = false;
    }

    public String getToken() { return token; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public LocalDateTime getDateTime() { return dateTime; }
    public Mode getMode() { return mode; }
    public boolean isCompleted() { return completed; }
    public void markCompleted() { completed = true; }
}
