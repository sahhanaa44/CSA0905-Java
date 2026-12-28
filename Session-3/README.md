# CSA0905 – Programming in Java | Session 3

**Student:** Sahhanaa Shree T  
**Register Number:** 192511283  
**Repository:** https://github.com/sahhanaa44/CSA0905-Java

## Project
Community Health-Centre Appointment and Queue Management System – Assignment 1 (CO1), based on the uploaded SIMATS brief.

## Structure
- `src/model/` – patient hierarchy, doctor, appointment, bill, interfaces and fee policies
- `src/service/` – registration, scheduling, conflict validation and queue selection
- `src/app/` – runnable demonstration
- `report/REPORT.md` – detailed report
- `TEST_CASES.md` – test scenarios

## Compile and run
From the `Session-3` folder in PowerShell:
```powershell
javac -d out src/model/*.java src/service/*.java src/app/*.java
java -cp out app.Main
```

The prototype uses in-memory collections. Capture actual execution screenshots after running it.
