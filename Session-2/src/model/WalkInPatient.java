package model;

public class WalkInPatient extends Patient {
    public WalkInPatient(String id, String name, int age, boolean subsidyEligible) {
        super(id, name, age, subsidyEligible);
    }

    @Override
    public int calculatePriority() {
        return getAge() >= 60 ? 2 : 1;
    }
}
