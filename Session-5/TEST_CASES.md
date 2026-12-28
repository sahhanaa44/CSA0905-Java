# Session 5 – Test Cases

| ID | Scenario | Expected result |
|---|---|---|
| T01 | Valid patient registration | Registered |
| T02 | Duplicate patient ID | Rejected |
| T03 | Blank patient ID/name | Rejected |
| T04 | Invalid age | Rejected |
| T05 | Available future doctor slot | Appointment and token created |
| T06 | Time not in doctor's schedule | Rejected |
| T07 | Same doctor/date/time twice | Second booking rejected |
| T08 | Emergency patient in queue | Selected first |
| T09 | Empty waiting queue | Returns null |
| T10 | Negative consultation fee | Rejected |
| T11 | Teleconsultation without meeting reference | Rejected |
| T12 | Eligible teleconsultation, Rs.600 | Rs.240 |
| T13 | Eligible in-person consultation, Rs.600 | Rs.300 |
| T14 | Summary | Patient and appointment counts displayed |

Record actual results and attach screenshots after running the program locally.
