package app;

import model.*;
import service.HealthCentreService;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        LocalDateTime slot1 = LocalDateTime.now().plusDays(1).withHour(10).withMinute(0).withSecond(0).withNano(0);
        LocalDateTime slot2 = slot1.plusHours(1);
        LocalDateTime[][] slots = {{slot1, slot2}};
        HealthCentreService centre = new HealthCentreService("CHC01", slots);

        Doctor doctor = new Doctor("D01", "Dr. Meera", "General Medicine", 500.00);
        centre.addDoctor(doctor);

        Patient normal = new WalkInPatient("P101", "Arun", 35, false);
        Patient senior = new AppointmentPatient("P102", "Lakshmi", 67, true);
        Patient emergency = new EmergencyPatient("P103", "Ravi", 42, "Severe breathing difficulty");

        centre.registerPatient(normal);
        centre.registerPatient(senior);
        centre.registerPatient(emergency);

        String token1 = centre.allocateAppointment(normal, doctor, slot1, Appointment.Mode.IN_PERSON);
        String token2 = centre.allocateAppointment(senior, doctor, slot2, Appointment.Mode.TELECONSULTATION);

        centre.addToWaitingQueue(normal);
        centre.addToWaitingQueue(senior);
        centre.addToWaitingQueue(emergency);

        System.out.println("Allocated tokens: " + token1 + ", " + token2);
        System.out.println("Next patient by priority: " + centre.nextPatient());
        System.out.println("Bill for " + token2 + ": Rs. "
                + centre.generateBill("BILL-02", token2).calculateAmount());
        System.out.println("\nDAILY SUMMARY\n" + centre.dailySummary());

        Appointment sample = new Appointment("DEMO-1", normal, doctor, slot1);
        Appointment tele = new Appointment("DEMO-2", senior, doctor, slot2, Appointment.Mode.TELECONSULTATION);
        System.out.println("Modes: " + sample.getMode() + ", " + tele.getMode());
        System.out.println("Static registered count: " + HealthCentreService.getRegisteredPatientCount());
    }
}
