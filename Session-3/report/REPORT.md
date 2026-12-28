# SIMATS – Programming in Java (CSA09)
## Session 3 Report – Assignment 1 (CO1)
**Student Name:** Sahhanaa Shree T  
**Register Number:** 192511283  
**Institution:** SIMATS – School of Computing  
**GitHub:** https://github.com/sahhanaa44/CSA0905-Java

**Project:** Community Health-Centre Appointment and Queue Management System

### Q1 – Analyse the Problem and Identify Objects
The system registers walk-in and appointment patients, assigns unique tokens, checks doctor availability, maintains a priority queue, calculates consultation bills and produces a daily summary. Inputs include patient ID, name, age, category, emergency status, doctor, date/time, consultation mode and payment status. Outputs include registration confirmation, token, appointment status, queue order, bill and daily report.

Main classes: Patient (shared data), WalkInPatient, AppointmentPatient and EmergencyPatient (patient categories), Doctor (specialisation, fee and slots), Appointment (patient/doctor/time/mode), Bill (amount/payment), HealthCentreService (registration, scheduling and queue). IDs must be nonblank and unique; doctor/time conflicts are rejected; emergency patients rank first, followed by senior citizens and normal patients. Tokens are unique within a centre/day; multi-branch deployments need branch-aware token generation.

### Q2 – Select Data Types and Represent the Data
Use String for IDs/names/status, int for age and token, LocalDate and LocalTime for appointment date/time, BigDecimal for consultation fees, and boolean for emergency/eligibility/payment flags. BigDecimal avoids currency rounding errors. A jagged array DoctorSlot[][] can represent doctors and their slots; Patient[][] can represent waiting queues. Validate blank IDs, age range, date/time formats and nonnegative fees. Parse dates/times with LocalDate.parse and LocalTime.parse. Use long for a long-running token sequence to reduce integer overflow risk.

### Q3 – Develop the Decision and Iteration Logic
Appointment allocation: validate the patient, doctor and date; scan the doctor's slots; reserve the first matching unbooked slot; if no slot is available, return an unavailable result. Queue selection: return no patient for an empty queue; otherwise scan patients, select the highest priority (emergency > senior > normal), and preserve arrival order for equal priorities. Use if–else for priority, switch for modes, break to exit a successful search, continue to skip unsuitable slots and return to finish a method. Boundary cases include empty queues, unavailable slots, invalid dates and duplicate bookings.

### Q4 – Design Classes, Objects and Constructors
Patient is the base class; Doctor, Appointment and Bill model the remaining entities. Constructors validate required fields. Overloaded constructors can support default and fully specified patient creation. this(...) reuses constructors and super(...) initialises inherited Patient state. Private fields and validated constructors prevent invalid object states.

### Q5 – Apply Static Members and Object Life Cycle
A static token sequence can issue tokens shared within one running centre, and a static patient counter can track registrations. Static state is not shared across separate branches/processes; production systems should use a database sequence or branch-prefixed token. Objects become eligible for garbage collection when no reachable references remain; collection timing is not guaranteed.

### Q6 – Build an Inheritance Hierarchy
Use abstract Patient with WalkInPatient, AppointmentPatient and EmergencyPatient subclasses. Shared fields and validation remain in Patient; subclasses specialise visit type and priority. Subclass constructors invoke super(...). Inheritance suits stable categories; composition with a priority policy is more flexible if urgency changes independently of patient type.

### Q7 – Override Behaviour and Use Polymorphism
Patient defines calculatePriority(); EmergencyPatient overrides it with the highest priority and other categories provide their own behaviour. A Patient[] can hold multiple subclass objects; method calls are dispatched according to the runtime object. Overloading is compile-time polymorphism. @Override checks method signatures; final prevents overriding/extension; equals() and hashCode() should use the same identity fields.

### Q8 – Introduce Abstraction and Interfaces
Patient is abstract because only concrete patient categories should be instantiated. QueueEligible and Payable define queue and billing contracts. A class can implement multiple interfaces. A default interface method can provide shared eligibility behaviour and a static method can validate fee amounts.

### Q9 – Apply Encapsulation, Packages and Validation
Packages: model (entities/interfaces), service (registration, appointment and queue operations), app (main program). Fields are private and exposed through getters or controlled methods. Reject blank IDs, invalid ages, negative fees, null appointment values and conflicting doctor/time bookings. Encapsulation ensures updates pass through validation and prevents inconsistent object state.

### Q10 – Integrate, Test and Adapt the System
The prototype integrates registration, appointment allocation, queue selection and billing. Test valid and invalid IDs, duplicate registrations, available/unavailable slots, conflicts, emergency priority, negative fees and empty queues. Tele-consultation is added through appointment mode and a meeting reference. Subsidised fees are implemented through FeePolicy without rewriting registration or queue logic. The sample policy applies an 80% tele-consultation rate and a 50% eligible-patient subsidy. For a Rs.600 eligible tele-consultation, the final amount is Rs.240.

### UML Class Structure
```text
                 <<abstract>> Patient
                         |
        +----------------+----------------+
        |                |                |
   WalkInPatient  AppointmentPatient  EmergencyPatient

Doctor 1 -------- * Appointment * -------- 1 Patient
Appointment 1 --- 1 Bill
HealthCentreService -> Patient / Doctor / Appointment
Bill -> FeePolicy
```

### Test Plan
| ID | Scenario | Expected result |
|---|---|---|
| T01 | Valid patient registration | Registered |
| T02 | Duplicate/blank patient ID | Rejected |
| T03 | Available doctor slot | Appointment and token created |
| T04 | Same doctor/date/time twice | Second booking rejected |
| T05 | Emergency and normal patients | Emergency selected first |
| T06 | Negative fee | Rejected |
| T07 | Tele-consultation without meeting reference | Rejected |
| T08 | Eligible tele-consultation, Rs.600 | Rs.240 |
| T09 | Empty queue | No patient returned |
| T10 | Summary | Patient/appointment counts displayed |

### Conclusion
The design separates patient data, scheduling, queue decisions and billing. Inheritance and polymorphism support patient categories, while interfaces and fee-policy composition make extensions easier. The prototype uses in-memory data and is intended for academic demonstration. Persistent storage, concurrency control and branch-aware token generation are future improvements.

**Execution evidence:** Run the Java program and attach your own terminal screenshots and actual test observations before submission.
