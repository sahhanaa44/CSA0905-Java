# Session 6 – Test Cases

| ID | Scenario | Expected result |
|---|---|---|
| T01 | Valid patient registration | Patient registered |
| T02 | Duplicate patient ID | Rejected |
| T03 | Blank patient ID/name | Rejected |
| T04 | Invalid age | Rejected |
| T05 | Available future slot | Appointment and token created |
| T06 | Time not in doctor's schedule | Rejected |
| T07 | Duplicate doctor/date/time | Second booking rejected |
| T08 | Emergency patient in queue | Selected first |
| T09 | Empty queue | Returns null |
| T10 | Negative doctor fee | Rejected |
| T11 | Teleconsultation without meeting reference | Rejected |
| T12 | Eligible teleconsultation, base fee Rs.600 | Rs.240 calculated |
| T13 | Eligible in-person, base fee Rs.600 | Rs.300 calculated |
| T14 | Summary | Patient and appointment counts displayed |

Record actual observations and screenshots after running locally.
