package model;

public class Bill implements Payable {
    private final String billId;
    private final Appointment appointment;
    private final double amount;

    public Bill(String billId, Appointment appointment) {
        if (billId == null || billId.isBlank()) throw new IllegalArgumentException("Bill ID is required");
        if (appointment == null) throw new IllegalArgumentException("Appointment is required");
        this.billId = billId;
        this.appointment = appointment;
        double fee = appointment.getDoctor().getConsultationFee();
        if (appointment.getMode() == Appointment.Mode.TELECONSULTATION) fee *= 0.80;
        if (appointment.getPatient().isSubsidyEligible()) fee *= 0.50;
        this.amount = Payable.roundCurrency(fee);
    }

    public String getBillId() { return billId; }
    public Appointment getAppointment() { return appointment; }
    @Override
    public double calculateAmount() { return amount; }
}
