package model;

public class Bill implements Payable {
    private final String billId;
    private final Appointment appointment;
    private final double amount;

    public Bill(String billId, Appointment appointment) {
        this(billId, appointment, new CommunityFeePolicy());
    }

    public Bill(String billId, Appointment appointment, FeePolicy feePolicy) {
        if (billId == null || billId.isBlank()) throw new IllegalArgumentException("Bill ID is required");
        if (appointment == null || feePolicy == null) throw new IllegalArgumentException("Appointment and fee policy are required");
        this.billId = billId;
        this.appointment = appointment;
        double baseFee = appointment.getDoctor().getConsultationFee();
        this.amount = Payable.roundCurrency(feePolicy.apply(baseFee, appointment.getPatient(), appointment));
    }

    public String getBillId() { return billId; }
    public Appointment getAppointment() { return appointment; }
    @Override
    public double calculateAmount() { return amount; }
}
