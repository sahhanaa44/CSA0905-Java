package model;
public class WalkInPatient extends Patient {
    public WalkInPatient(String id,String name,int age){ super(id,name,age,false); }
    @Override public int calculatePriority(){ return getAge()>=60 ? 50 : 10; }
}
