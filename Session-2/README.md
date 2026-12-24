# Community Health-Centre Appointment and Queue Management System

**Student:** Sahhanaa Shree T  
**Register Number:** 192511283  
**Course:** CSA09 – Programming in Java | Assignment 1 – CO1

## Requirements
- Java 17 or later
- Terminal / Command Prompt

## Compile and run (Windows PowerShell)
```powershell
javac -d out src/model/*.java src/service/*.java src/app/*.java
java -cp out app.Main
```

## Project structure
- `src/model/` – patient hierarchy, doctor, appointment, bill and interfaces
- `src/service/` – registration, scheduling, queue, billing and summary logic
- `src/app/` – application entry point

## Features
1. Patient registration with unique patient IDs.
2. Doctor registration and specialisation/fee details.
3. Appointment allocation with configured slots and conflict checks.
4. Branch-prefixed token generation.
5. Priority queue for emergency, senior and regular patients.
6. Bill generation with teleconsultation discount and eligible-patient subsidy.
7. Daily summary and validation of invalid data.

The application uses in-memory collections; data is not retained after exit. Run locally and capture your own output screenshot for the report.
