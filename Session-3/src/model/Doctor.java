package model;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.*;
public class Doctor {
    private final String doctorId, name, specialisation;
    private final BigDecimal fee;
    private final Set<LocalTime> availableSlots = new TreeSet<>();
    public Doctor(String id,String name,String specialisation,BigDecimal fee,Collection<LocalTime> slots){
        if(id==null||id.isBlank()||name==null||name.isBlank()||specialisation==null||specialisation.isBlank()) throw new IllegalArgumentException("Doctor details required");
        if(!Payable.validAmount(fee)) throw new IllegalArgumentException("Invalid fee");
        doctorId=id; this.name=name; this.specialisation=specialisation; this.fee=fee;
        if(slots!=null) availableSlots.addAll(slots);
    }
    public String getDoctorId(){return doctorId;}
    public String getName(){return name;}
    public String getSpecialisation(){return specialisation;}
    public BigDecimal getFee(){return fee;}
    public boolean hasSlot(LocalTime time){return availableSlots.contains(time);}
}
