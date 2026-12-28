package service;
import model.*;
import java.time.*;
import java.util.*;
public class HealthCentreService {
    private final Map<String,Patient> patients=new LinkedHashMap<>();
    private final List<Appointment> appointments=new ArrayList<>();
    public void registerPatient(Patient patient){
        Objects.requireNonNull(patient);
        if(patients.putIfAbsent(patient.getPatientId(),patient)!=null)
            throw new IllegalArgumentException("Duplicate patient ID");
    }
    public Appointment allocateAppointment(Patient patient,Doctor doctor,LocalDate date,
            LocalTime time,Appointment.Mode mode,String meetingReference){
        if(!patients.containsKey(patient.getPatientId()))
            throw new IllegalArgumentException("Patient must be registered first");
        if(!doctor.getSlots().contains(time))
            throw new IllegalArgumentException("Requested time is not in doctor's schedule");
        boolean conflict=appointments.stream().anyMatch(a ->
            a.getDoctor().getDoctorId().equals(doctor.getDoctorId())
            && a.getDate().equals(date) && a.getTime().equals(time));
        if(conflict) throw new IllegalArgumentException("Doctor already has an appointment at this time");
        Appointment appointment=new Appointment(patient,doctor,date,time,mode,meetingReference);
        appointments.add(appointment); return appointment;
    }
    public Patient selectNextPatient(Collection<Patient> waiting){
        return waiting.stream().max(Comparator.comparingInt(Patient::calculatePriority)).orElse(null);
    }
    public int getPatientCount(){return patients.size();}
    public int getAppointmentCount(){return appointments.size();}
    public List<Appointment> getAppointments(){return Collections.unmodifiableList(appointments);}
}