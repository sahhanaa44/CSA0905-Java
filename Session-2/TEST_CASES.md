# Session 2 – Test Cases

| ID | Scenario | Expected result |
|---|---|---|
| T01 | Valid patient registration | Patient registered |
| T02 | Duplicate patient ID | Rejected |
| T03 | Valid future appointment | Token allocated |
| T04 | Same doctor and time | Conflict rejected |
| T05 | Requested time not in schedule | Rejected |
| T06 | Emergency patient in queue | Highest priority selected |
| T07 | Teleconsultation appointment | Remote mode and meeting reference stored |
| T08 | Eligible patient, Rs.600 in-person fee | Rs.300 |
| T09 | Eligible patient, Rs.600 teleconsultation fee | Rs.240 |
| T10 | Blank meeting reference | Rejected |
| T11 | Blank bill ID | Rejected |
| T12 | Daily summary | Appointment and queue counts displayed |
