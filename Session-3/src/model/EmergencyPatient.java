package model;
public class EmergencyPatient extends Patient {
    public EmergencyPatient(String id,String name,int age){ super(id,name,age,true); }
    @Override public int calculatePriority(){ return 1000; }
}
