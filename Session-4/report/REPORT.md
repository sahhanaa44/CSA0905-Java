# SIMATS – SCHOOL OF COMPUTING
## Programming in Java | CSA09
## Session 4 – Assignment 1 (CO1)

**Student:** Sahhanaa Shree T  
**Register Number:** 192511283  
**Repository:** https://github.com/sahhanaa44/CSA0905-Java  
**Project:** Community Health-Centre Appointment and Queue Management System

## Q1 – Problem Analysis and Objects (4 Marks)
Inputs are patient ID/name/age/category, emergency status, doctor, appointment date/time, consultation mode and payment status. Outputs are registration confirmation, token, appointment status, queue order, bill and daily summary. Classes: Patient (shared identity), WalkInPatient, AppointmentPatient and EmergencyPatient (categories), Doctor (specialisation, fee, slots), Appointment (patient/doctor/date/time/mode), Bill (amount/payment), HealthCentreService (registration, scheduling and queue), and FeePolicy (replaceable billing rule). Patient IDs are unique per centre; doctors cannot have overlapping bookings; emergency patients rank first, senior citizens second and normal patients third. Multi-branch tokens require branch-aware or database-generated IDs.

## Q2 – Data Types and Representation (4 Marks)
Use String for IDs/names, int for age, LocalDate and LocalTime for appointment values, long for token, BigDecimal for fees, and boolean/enum for payment status. BigDecimal avoids binary floating-point currency errors; long reduces token overflow risk. Example jagged arrays:
```java
String[][] doctorSlots={{"D01","09:00","09:30"},{"D02","10:00","10:30"}};
String[][] waitingLists={{"D01","P103","P102","P101"},{"D02","P205"}};
```
Validate blank IDs, age range, date/time parsing and nonnegative fees. Use LocalDate.parse/LocalTime.parse and handle DateTimeParseException.

## Q3 – Decision and Iteration Logic (4 Marks)
**Slot allocation pseudocode**
```text
IF patient is not registered OR doctor is NULL THEN RETURN invalid
IF requested date is before today THEN RETURN invalid
FOR each slot in doctor's available slots
  IF slot time differs from requested time THEN CONTINUE
  IF doctor/date/time is already booked THEN RETURN conflict
  CREATE appointment; GENERATE token; RETURN appointment
END FOR
RETURN no slot available; request another time
```
**Queue selection pseudocode**
```text
IF queue is empty THEN RETURN NULL
selected = NULL; highest = -1
FOR each patient in queue
  IF patient priority > highest THEN
    highest = patient priority; selected = patient
  END IF
END FOR
REMOVE selected; RETURN selected
```
Priorities: emergency 1000, senior 50, normal 10; preserve arrival order for ties. if–else handles priority, switch can handle mode, break exits a search, continue skips an unsuitable slot and return ends a method.

## Q4 – Classes, Objects and Constructors (4 Marks)
Patient contains ID/name/age; Doctor contains ID/name/specialisation/fee/slots; Appointment links patient and doctor to date/time/mode; Bill stores amount/payment status. One doctor has many appointments; each appointment refers to one patient and doctor. Appointment has overloaded constructors; the shorter constructor delegates using this(...), while patient subclasses call super(...). Constructors reject invalid IDs, names, ages, dates and fees.

## Q5 – Static Members and Object Life Cycle (4 Marks)
A static token sequence is shared by Patient objects in one JVM. A synchronized static method avoids duplicate increments among threads in that JVM. Static state is not shared across separate branches/processes; use a database sequence or branch-prefixed token in production. An object becomes eligible for garbage collection when no reachable references remain; collection timing is not guaranteed.

## Q6 – Inheritance Hierarchy (4 Marks)
```text
             <<abstract>> Patient
                     |
       +-------------+-------------+
       |             |             |
 WalkInPatient AppointmentPatient EmergencyPatient
```
Patient stores common fields and validation. Subclasses specialise patient category and priority. Constructors call super(...). Inheritance suits stable categories; composition with a priority policy is more flexible if urgency changes independently.

## Q7 – Overriding and Polymorphism (4 Marks)
Patient declares calculatePriority(); EmergencyPatient overrides it to return 1000. A Patient[] can contain different subclasses; calling calculatePriority() dispatches to the runtime object's method. Overloading is compile-time resolution. @Override verifies signatures; final prevents overriding/extension; equals() and hashCode() must use consistent identity fields such as patient ID.

## Q8 – Abstraction and Interfaces (4 Marks)
Patient is abstract because only concrete patient categories should be instantiated. QueueEligible declares priority behaviour and a default eligibility method. Payable declares bill calculation and a static amount validator. Bill implements Payable; Patient subclasses implement QueueEligible. FeePolicy separates billing rules from Bill, allowing CommunityFeePolicy to implement teleconsultation and subsidy logic.

## Q9 – Encapsulation, Packages and Validation (6 Marks)
Packages: model (entities/interfaces), service (registration/scheduling/queue), app (main). Fields are private; getters provide read access and controlled methods update state. The Patient constructor is protected for subclasses; public methods form the supported API. Reject blank IDs, invalid ages, negative fees, null appointment fields, past dates, unregistered patients, unavailable slots and duplicate doctor/date/time bookings. Encapsulation prevents external code from bypassing validation and creating inconsistent objects.

## Q10 – Integration, Testing and Adaptation (12 Marks)
The prototype integrates registration, token generation, doctor schedules, appointment allocation, priority queue selection and bill generation. The new requirements affect Appointment (mode and meeting reference), FeePolicy and Bill. Retain the stable patient/doctor/queue model and extend it using a fee strategy; a full redesign is unnecessary.

**Fee example:** Rs.600 base × 80% teleconsultation rate = Rs.480; eligible subsidy of 50% gives final fee **Rs.240**. Eligible in-person fee: Rs.600 × 50% = Rs.300.

| ID | Scenario | Expected result |
|---|---|---|
| T01 | Valid registration | Registered |
| T02 | Duplicate/blank ID | Rejected |
| T03 | Invalid age | Rejected |
| T04 | Available future slot | Appointment/token created |
| T05 | Unlisted slot | Rejected |
| T06 | Duplicate doctor/date/time | Conflict rejected |
| T07 | Emergency patient in queue | Selected first |
| T08 | Empty queue | Returns null |
| T09 | Negative fee | Rejected |
| T10 | Teleconsultation without reference | Rejected |
| T11 | Eligible teleconsultation, Rs.600 | Rs.240 |
| T12 | Eligible in-person, Rs.600 | Rs.300 |

**Limitations:** This academic prototype uses in-memory storage, a JVM-local token counter and demonstration data. Production deployment needs database persistence, authentication, branch-aware unique IDs and transaction-safe booking. Execute the program locally and add actual test observations/screenshots before submission.

## Conclusion
The design applies classes, constructors, static members, inheritance, overriding, polymorphism, abstraction, interfaces, packages and encapsulation. Teleconsultation and subsidised fees are added without destabilising registration and queue logic. Persistent storage, concurrent booking protection and real payment/notification integration are future improvements.
