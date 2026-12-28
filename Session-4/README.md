# CSA0905 – Programming in Java | Session 4

**Student:** Sahhanaa Shree T  
**Register Number:** 192511283  
**Institution:** SIMATS – School of Computing  
**Course:** Programming in Java (CSA09)  
**Repository:** https://github.com/sahhanaa44/CSA0905-Java

## Project
Community Health-Centre Appointment and Queue Management System – Assignment 1 (CO1).

## Structure
- src/model – patient hierarchy, doctor, appointment, bill, interfaces and fee policy
- src/service – registration, scheduling, conflict validation and queue selection
- src/app – runnable demonstration
- report/REPORT.md – complete answers to Q1–Q10
- TEST_CASES.md – normal, boundary and invalid test scenarios

## Java version
Java 17 or later.

## Compile and run (PowerShell)
From the Session-4 folder:
```powershell
javac -d out src/model/*.java src/service/*.java src/app/*.java
java -cp out app.Main
```

The prototype uses in-memory collections. Run locally and capture actual execution screenshots before submission.
