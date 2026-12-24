# CSA0905 – Programming in Java | Session 2

**Student:** Sahhanaa Shree T  
**Register Number:** 192511283  
**Repository:** https://github.com/sahhanaa44/CSA0905-Java

## Project
Community Health-Centre Appointment and Queue Management System. Session 2 extends the first session with a specialised teleconsultation appointment and a replaceable fee policy for eligible-patient subsidies.

## Structure
- `src/model/` – patient, doctor, appointment, bill, interfaces and fee policies
- `src/service/` – registration, scheduling, queue and summary operations
- `src/app/` – runnable demonstration
- `TEST_CASES.md` – test scenarios

## Compile and run
Run from the Session-2 directory:
```powershell
javac -d out src/model/*.java src/service/*.java src/app/*.java
java -cp out app.Main
```

## Session 2 additions
- `TeleconsultationAppointment` stores a remote meeting reference.
- `FeePolicy` defines a reusable fee calculation contract.
- `CommunityFeePolicy` applies an 80% teleconsultation rate and a 50% eligible-patient subsidy.
- `Bill` delegates fee calculation to the policy.

The project uses in-memory data for demonstration. Capture your own execution screenshot for submission.
