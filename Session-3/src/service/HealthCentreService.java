package service;
import model.*;
import java.time.*;
import java.util.*;
public class HealthCentreService {
    private final Map<String,Patient> patients=new LinkedHashMap<>();
    private final List<Appointment> appointments=new ArrayList<>();
    public void register(Patient p){
        if(patients.putIfAbsent(p.getPatientId(),p)!=null) throw new IllegalArgumentException("Duplicate patient ID");
    }
    public Appointment book(Patient p,Doctor d,LocalDate date,LocalTime time,Appointment.Mode mode,String meetingRef){
        if(!patients.containsKey(p.getPatientId())) throw new IllegalArgumentException("Register patient first");
        if(!d.hasSlot(time)) throw new IllegalArgumentException("Slot unavailable");
        boolean conflict=appointments.stream().anyMatch(a->a.getDoctor().getDoctorId().equals(d.getDoctorId()) && a.getDate().equals(date) && a.getTime().equals(time));
        if(conflict) throw new IllegalArgumentException("Doctor slot conflict");
        Appointment a=new Appointment(p,d,date,time,mode,meetingRef); appointments.add(a); return a;
    }
    public Patient nextPatient(Collection<Patient> waiting){
        return waiting.stream().max(Comparator.comparingInt(Patient::calculatePriority)).orElse(null);
    }
    public int patientCount(){return patients.size();}
    public int appointmentCount(){return appointments.size();}
    public List<Appointment> getAppointments(){return Collections.unmodifiableList(appointments);}
}
