package model;
import java.math.BigDecimal;
public interface FeePolicy {
    BigDecimal calculate(Doctor doctor, Appointment appointment, boolean subsidyEligible);
}
