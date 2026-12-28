package model;
import java.time.*;
public class Appointment {
    public enum Mode { IN_PERSON, TELECONSULTATION }
    private final Patient patient; private final Doctor doctor;
    private final LocalDate date; private final LocalTime time; private final long token;
    private final Mode mode; private final String meetingReference;
    public Appointment(Patient patient,Doctor doctor,LocalDate date,LocalTime time,Mode mode,String meetingReference){
        if(patient==null||doctor==null||date==null||time==null||mode==null) throw new IllegalArgumentException("Appointment details required");
        if(date.isBefore(LocalDate.now())) throw new IllegalArgumentException("Past date");
        if(mode==Mode.TELECONSULTATION && (meetingReference==null||meetingReference.isBlank())) throw new IllegalArgumentException("Meeting reference required");
        this.patient=patient; this.doctor=doctor; this.date=date; this.time=time; this.mode=mode;
        this.meetingReference=meetingReference; this.token=Patient.nextToken();
    }
    public Patient getPatient(){return patient;} public Doctor getDoctor(){return doctor;}
    public LocalDate getDate(){return date;} public LocalTime getTime(){return time;}
    public long getToken(){return token;} public Mode getMode(){return mode;}
    public String getMeetingReference(){return meetingReference;}
}
