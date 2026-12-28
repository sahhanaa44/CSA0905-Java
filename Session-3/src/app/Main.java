package app;
import model.*;
import service.HealthCentreService;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;
public class Main {
    public static void main(String[] args){
        HealthCentreService centre=new HealthCentreService();
        Patient walkIn=new WalkInPatient("P101","Arun",35);
        Patient senior=new AppointmentPatient("P102","Meena",67);
        Patient emergency=new EmergencyPatient("P103","Kavin",42);
        centre.register(walkIn); centre.register(senior); centre.register(emergency);
        Doctor doctor=new Doctor("D01","Dr. Ravi","General Medicine",new BigDecimal("600.00"),
            List.of(LocalTime.of(10,0),LocalTime.of(10,30)));
        Appointment a=centre.book(senior,doctor,LocalDate.now().plusDays(1),LocalTime.of(10,0),
            Appointment.Mode.TELECONSULTATION,"MEET-102");
        Bill bill=new Bill("BILL-01",a,new CommunityFeePolicy(),true);
        Patient next=centre.nextPatient(List.of(walkIn,senior,emergency));
        System.out.println("Registered patients: "+centre.patientCount());
        System.out.println("Appointment token: "+a.getToken()+" | Mode: "+a.getMode());
        System.out.println("Next patient: "+next.getName());
        System.out.println("Bill amount: Rs."+bill.calculateAmount());
        System.out.println("Appointments today/in system: "+centre.appointmentCount());
    }
}
