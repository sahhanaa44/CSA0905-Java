package service;

import model.*;
import java.time.LocalDateTime;
import java.util.*;

public class HealthCentreService {
    private static int tokenSequence = 100;
    private static int registeredPatientCount = 0;

    private final String branchCode;
    private final Map<String, Patient> patients = new LinkedHashMap<>();
    private final List<Doctor> doctors = new ArrayList<>();
    private final List<Appointment> appointments = new ArrayList<>();
    private final PriorityQueue<Patient> waitingQueue = new PriorityQueue<>(
        Comparator.comparingInt(Patient::calculatePriority).reversed()
    );

    private final LocalDateTime[][] doctorSlots;

    public HealthCentreService(String branchCode, LocalDateTime[][] doctorSlots) {
        if (branchCode == null || branchCode.isBlank()) throw new IllegalArgumentException("Branch code required");
        this.branchCode = branchCode;
        this.doctorSlots = doctorSlots == null ? new LocalDateTime[0][] : doctorSlots;
    }

    public void addDoctor(Doctor doctor) { doctors.add(Objects.requireNonNull(doctor)); }

    public void registerPatient(Patient patient) {
        Objects.requireNonNull(patient);
        if (patients.putIfAbsent(patient.getPatientId(), patient) != null)
            throw new IllegalArgumentException("Patient ID already exists");
        registeredPatientCount++;
    }

    public String allocateAppointment(Patient patient, Doctor doctor, LocalDateTime requested,
                                      Appointment.Mode mode) {
        if (!patients.containsKey(patient.getPatientId())) throw new IllegalArgumentException("Register patient first");
        if (!doctors.contains(doctor)) throw new IllegalArgumentException("Doctor is not registered");
        if (requested == null || requested.isBefore(LocalDateTime.now()))
            throw new IllegalArgumentException("Appointment must be in the future");
        if (hasConflict(doctor, requested)) throw new IllegalStateException("Doctor already has an appointment at this time");

        int doctorIndex = doctors.indexOf(doctor);
        if (doctorIndex < doctorSlots.length && doctorSlots[doctorIndex] != null
                && doctorSlots[doctorIndex].length > 0) {
            boolean found = Arrays.asList(doctorSlots[doctorIndex]).contains(requested);
            if (!found) throw new IllegalStateException("Requested time is not an available doctor slot");
        }

        String token = branchCode + "-" + (++tokenSequence);
        appointments.add(new Appointment(token, patient, doctor, requested, mode));
        return token;
    }

    private boolean hasConflict(Doctor doctor, LocalDateTime time) {
        return appointments.stream().anyMatch(a -> a.getDoctor().equals(doctor)
                && a.getDateTime().equals(time));
    }

    public void addToWaitingQueue(Patient patient) {
        if (!patients.containsKey(patient.getPatientId())) throw new IllegalArgumentException("Register patient first");
        waitingQueue.offer(patient);
    }

    public Patient nextPatient() { return waitingQueue.poll(); }

    public Bill generateBill(String billId, String token) {
        return appointments.stream().filter(a -> a.getToken().equals(token)).findFirst()
                .map(a -> new Bill(billId, a))
                .orElseThrow(() -> new IllegalArgumentException("Appointment token not found"));
    }

    public List<Appointment> getAppointments() { return Collections.unmodifiableList(appointments); }
    public int getPatientCount() { return patients.size(); }
    public static int getRegisteredPatientCount() { return registeredPatientCount; }
    public String getBranchCode() { return branchCode; }

    public String dailySummary() {
        long tele = appointments.stream().filter(a -> a.getMode() == Appointment.Mode.TELECONSULTATION).count();
        return "Branch: " + branchCode + "\nRegistered patients: " + patients.size()
                + "\nAppointments: " + appointments.size() + "\nTeleconsultations: " + tele
                + "\nWaiting patients: " + waitingQueue.size();
    }
}
