package app;

import model.*;
import service.HealthCentreService;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        LocalDateTime tomorrow = LocalDateTime.now().plusDays(1).withHour(10).withMinute(0).withSecond(0).withNano(0);
        LocalDateTime later = tomorrow.plusHours(1);
        HealthCentreService centre = new HealthCentreService("CHC02", new LocalDateTime[][]{{tomorrow, later}});

        Doctor doctor = new Doctor("D02", "Dr. Meera", "General Medicine", 600.00);
        centre.addDoctor(doctor);

        Patient regular = new WalkInPatient("P201", "Arun", 35, false);
        Patient eligible = new AppointmentPatient("P202", "Lakshmi", 67, true);
        Patient emergency = new EmergencyPatient("P203", "Ravi", 42, "Breathing difficulty");

        centre.registerPatient(regular);
        centre.registerPatient(eligible);
        centre.registerPatient(emergency);

        String regularToken = centre.allocateAppointment(regular, doctor, tomorrow, Appointment.Mode.IN_PERSON);
        String remoteToken = centre.allocateAppointment(eligible, doctor, later, Appointment.Mode.TELECONSULTATION);
        TeleconsultationAppointment remote = new TeleconsultationAppointment(
                remoteToken, eligible, doctor, later, "MEET-SESSION2-01");

        centre.addToWaitingQueue(regular);
        centre.addToWaitingQueue(eligible);
        centre.addToWaitingQueue(emergency);

        Bill standardBill = new Bill("B201", centre.getAppointments().get(0));
        Bill subsidisedRemoteBill = new Bill("B202", remote, new CommunityFeePolicy());

        System.out.println("In-person token: " + regularToken);
        System.out.println("Teleconsultation token: " + remoteToken);
        System.out.println("Meeting reference: " + remote.getMeetingReference());
        System.out.println("Standard bill: Rs. " + standardBill.calculateAmount());
        System.out.println("Eligible teleconsultation bill: Rs. " + subsidisedRemoteBill.calculateAmount());
        System.out.println("Next patient: " + centre.nextPatient());
        System.out.println("\nDAILY SUMMARY\n" + centre.dailySummary());
    }
}
