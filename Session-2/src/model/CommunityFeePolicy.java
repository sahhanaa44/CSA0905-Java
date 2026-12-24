package model;

public class CommunityFeePolicy implements FeePolicy {
    private static final double TELECONSULTATION_RATE = 0.80;
    private static final double SUBSIDY_RATE = 0.50;

    @Override
    public double apply(double baseFee, Patient patient, Appointment appointment) {
        double fee = baseFee;
        if (appointment.getMode() == Appointment.Mode.TELECONSULTATION)
            fee *= TELECONSULTATION_RATE;
        if (patient.isSubsidyEligible())
            fee *= SUBSIDY_RATE;
        return Payable.roundCurrency(fee);
    }
}