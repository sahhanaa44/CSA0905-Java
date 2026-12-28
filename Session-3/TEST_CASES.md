# Session 3 – Test Cases
| ID | Scenario | Expected result |
|---|---|---|
| T01 | Valid patient registration | Registered |
| T02 | Duplicate patient ID | Rejected |
| T03 | Blank patient ID | Rejected |
| T04 | Valid doctor slot | Appointment and token created |
| T05 | Same doctor/date/time twice | Second booking rejected |
| T06 | Emergency patient in queue | Highest priority selected |
| T07 | Senior citizen in queue | Priority above normal patient |
| T08 | Negative doctor fee | Rejected |
| T09 | Teleconsultation without meeting reference | Rejected |
| T10 | Eligible teleconsultation, Rs.600 fee | Rs.240 calculated |
| T11 | Empty waiting list | Returns null |
| T12 | Daily/in-system summary | Patient and appointment counts displayed |

Run `Main` to verify the integrated demonstration. Add your own terminal screenshots and record actual results after execution.
