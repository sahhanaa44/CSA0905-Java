package model;
import java.util.Objects;
public abstract class Patient implements QueueEligible {
    private final String patientId, name;
    private final int age;
    private static long tokenSequence = 1000;
    protected Patient(String id, String name, int age) {
        if (id == null || id.isBlank() || name == null || name.isBlank())
            throw new IllegalArgumentException("Patient ID and name are required");
        if (age < 0 || age > 125) throw new IllegalArgumentException("Invalid age");
        this.patientId=id; this.name=name; this.age=age;
    }
    public String getPatientId(){return patientId;}
    public String getName(){return name;}
    public int getAge(){return age;}
    public static synchronized long nextToken(){return ++tokenSequence;}
    @Override public int calculatePriority(){return age >= 60 ? 50 : 10;}
    @Override public boolean equals(Object o){return o instanceof Patient p && patientId.equals(p.patientId);}
    @Override public int hashCode(){return Objects.hash(patientId);}
}
