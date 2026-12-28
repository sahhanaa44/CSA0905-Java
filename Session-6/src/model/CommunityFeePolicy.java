package model;
import java.math.*;
public class CommunityFeePolicy implements FeePolicy {
    @Override public BigDecimal calculate(Doctor doctor,Appointment appointment,boolean eligible){
        BigDecimal amount=doctor.getConsultationFee();
        if(appointment.getMode()==Appointment.Mode.TELECONSULTATION) amount=amount.multiply(new BigDecimal("0.80"));
        if(eligible) amount=amount.multiply(new BigDecimal("0.50"));
        return amount.setScale(2,RoundingMode.HALF_UP);
    }
}