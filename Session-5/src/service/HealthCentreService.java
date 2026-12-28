package service;
import model.*;
import java.time.*;
import java.util.*;
public class HealthCentreService {
    private final Map<String,Patient> patients=new LinkedHashMap<>();
    private final List<Appointment> appointments=new ArrayList<>();
    public void registerPatient(Patient p){
        Objects.requireNonNull(p);
        if(patients.putIfAbsent(p.getPatientId(),p)!=null) throw new IllegalArgumentException("Duplicate patient ID");
    }
    public Appointment allocateAppointment(Patient p,Doctor d,LocalDate date,LocalTime time,Appointment.Mode mode,String ref){
        if(!patients.containsKey(p.getPatientId())) throw new IllegalArgumentException("Register patient first");
        if(!d.getSlots().contains(time)) throw new IllegalArgumentException("Time unavailable");
        boolean conflict=appointments.stream().anyMatch(a->a.getDoctor().getDoctorId().equals(d.getDoctorId())&&a.getDate().equals(date)&&a.getTime().equals(time));
        if(conflict) throw new IllegalArgumentException("Doctor slot conflict");
        Appointment a=new Appointment(p,d,date,time,mode,ref); appointments.add(a); return a;
    }
    public Patient selectNextPatient(Collection<Patient> queue){
        return queue.stream().max(Comparator.comparingInt(Patient::calculatePriority)).orElse(null);
    }
    public int getPatientCount(){return patients.size();}
    public int getAppointmentCount(){return appointments.size();}
}
