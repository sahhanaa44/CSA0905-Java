package model;

import java.time.LocalDateTime;

public class TeleconsultationAppointment extends Appointment {
    private final String meetingReference;

    public TeleconsultationAppointment(String token, Patient patient, Doctor doctor,
                                       LocalDateTime dateTime, String meetingReference) {
        super(token, patient, doctor, dateTime, Mode.TELECONSULTATION);
        if (meetingReference == null || meetingReference.isBlank())
            throw new IllegalArgumentException("Meeting reference is required");
        this.meetingReference = meetingReference;
    }

    public String getMeetingReference() { return meetingReference; }
}