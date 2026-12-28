# CSA0905 – Programming in Java | Session 6

**Student:** Sahhanaa Shree T  
**Register Number:** 192511283  
**Institution:** SIMATS – School of Computing  
**Course:** Programming in Java (CSA09)

## Project
Community Health-Centre Appointment and Queue Management System – Assignment 1 (CO1).

## Structure
- src/model – patient hierarchy, doctor, appointment, bill, interfaces and fee policy
- src/service – registration, appointment allocation, conflict validation and queue selection
- src/app – runnable Java demonstration
- report – assignment report
- TEST_CASES.md – test scenarios

## Compile and run (PowerShell)
```powershell
javac -d out src/model/*.java src/service/*.java src/app/*.java
java -cp out app.Main
```

## Result
Demonstrates patient registration, appointment allocation, emergency queue priority, teleconsultation and subsidised billing. Uses in-memory data for coursework.
