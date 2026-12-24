# Test cases

Run the program and record actual outcomes in your report.

| ID | Test | Expected |
|---|---|---|
| T01 | Valid patient registration | Accepted |
| T02 | Duplicate patient ID | Rejected |
| T03 | Age below zero | Rejected |
| T04 | Configured free slot | Token allocated |
| T05 | Same doctor and time twice | Conflict rejected |
| T06 | Emergency patient in queue | Highest priority |
| T07 | Rs.500 teleconsultation | Rs.400 |
| T08 | Rs.500 teleconsultation + subsidy | Rs.200 |
| T09 | Unknown token bill | Rejected |
| T10 | Empty queue | No patient returned |
