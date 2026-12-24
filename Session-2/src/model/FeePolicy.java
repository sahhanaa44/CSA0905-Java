package model;

public interface FeePolicy {
    double apply(double baseFee, Patient patient, Appointment appointment);
}