# Session 6 – Assignment 1 (CO1)
## Community Health-Centre Appointment and Queue Management System

**Student:** Sahhanaa Shree T  
**Register Number:** 192511283  
**Course:** Programming in Java (CSA09)

### Q1 – Problem analysis
The system registers walk-in, appointment and emergency patients, manages doctors and slots, allocates tokens, selects queue priority and generates bills. Patient, Doctor, Appointment, Bill and HealthCentreService are the main classes. Patient IDs and tokens are unique per centre; a doctor cannot have overlapping appointments. Emergency patients receive the highest priority.

### Q2 – Data representation
Use String for IDs, int for age, LocalDate and LocalTime for appointment date/time, long for tokens, BigDecimal for fees and boolean/enum for payment status. Jagged arrays can represent doctors with different slot counts. Validate input and use BigDecimal to avoid currency precision errors.

### Q3 – Decision and iteration
Appointment allocation checks registration, date, doctor's available slots and conflicts before creating an appointment. Queue selection scans patients and selects the highest priority. Emergency = 1000, senior = 50 and normal = 10. Empty queues and unavailable slots are handled explicitly.

### Q4 – Classes and constructors
Patient, Doctor, Appointment and Bill represent the main entities. Appointment has overloaded constructors; subclass constructors use super to initialise common patient data. Constructors reject invalid values.

### Q5 – Static members and object life cycle
Patient.nextToken() uses a static synchronized sequence. Static state is shared only within one JVM, so multiple branches require a database sequence or branch-prefixed token. Unreferenced objects become eligible for garbage collection.

### Q6 – Inheritance
Patient is an abstract parent class. WalkInPatient, AppointmentPatient and EmergencyPatient inherit common patient details and specialise priority behaviour. Composition is suitable for changeable fee policies.

### Q7 – Overriding and polymorphism
calculatePriority() is overridden by EmergencyPatient. A parent-type Patient reference invokes the subclass implementation at runtime. Method overloading is resolved at compile time; equals and hashCode use patient ID identity.

### Q8 – Abstraction and interfaces
Patient is abstract. QueueEligible defines queue priority and a default eligibility method. Payable defines bill calculation and static amount validation. FeePolicy separates fee calculation from billing.

### Q9 – Encapsulation and packages
The code is organised into model, service and app packages. Fields are private, constructors validate input, and public getters expose controlled read access. The service rejects duplicate IDs, unavailable slots and appointment conflicts.

### Q10 – Integration and adaptation
The prototype supports registration, appointment allocation, queue handling and billing. Appointment adds teleconsultation mode and meeting reference. CommunityFeePolicy applies an 80% teleconsultation rate and a 50% eligible-patient subsidy. For a Rs.600 base fee, eligible teleconsultation costs Rs.240 and eligible in-person consultation costs Rs.300.

### Conclusion
The solution applies object-oriented Java concepts and extends the existing model through appointment mode and a replaceable fee policy. The prototype uses in-memory data; persistent storage, authentication and distributed token generation are future improvements.
