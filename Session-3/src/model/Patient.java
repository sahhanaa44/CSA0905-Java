package model;
public abstract class Patient implements QueueEligible {
    private final String patientId;
    private final String name;
    private final int age;
    private final boolean emergency;
    private static long tokenSequence = 1000;
    protected Patient(String id, String name, int age, boolean emergency) {
        if (id == null || id.isBlank() || name == null || name.isBlank()) throw new IllegalArgumentException("ID/name required");
        if (age < 0 || age > 125) throw new IllegalArgumentException("Invalid age");
        this.patientId=id; this.name=name; this.age=age; this.emergency=emergency;
    }
    public String getPatientId(){ return patientId; }
    public String getName(){ return name; }
    public int getAge(){ return age; }
    public boolean isEmergency(){ return emergency; }
    public static synchronized long nextToken(){ return ++tokenSequence; }
    @Override public int calculatePriority(){ return emergency ? 100 : (age >= 60 ? 50 : 10); }
    @Override public boolean equals(Object o){ return o instanceof Patient p && patientId.equals(p.patientId); }
    @Override public int hashCode(){ return patientId.hashCode(); }
}
