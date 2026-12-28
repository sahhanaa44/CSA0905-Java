package model;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.*;
public class Doctor {
    private final String doctorId,name,specialisation;
    private final BigDecimal consultationFee;
    private final List<LocalTime> slots;
    public Doctor(String id,String name,String specialisation,BigDecimal fee,List<LocalTime> slots){
        if(id==null||id.isBlank()||name==null||name.isBlank()||specialisation==null||specialisation.isBlank())
            throw new IllegalArgumentException("Doctor details are required");
        if(!Payable.isValidAmount(fee)) throw new IllegalArgumentException("Fee cannot be negative");
        this.doctorId=id; this.name=name; this.specialisation=specialisation; this.consultationFee=fee;
        this.slots=new ArrayList<>(slots==null?List.of():slots);
    }
    public String getDoctorId(){return doctorId;}
    public String getName(){return name;}
    public String getSpecialisation(){return specialisation;}
    public BigDecimal getConsultationFee(){return consultationFee;}
    public List<LocalTime> getSlots(){return Collections.unmodifiableList(slots);}
}