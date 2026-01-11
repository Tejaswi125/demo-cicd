Feature: Student Result Behavior

Scenario: Student fails when marks are less than 35
  Given student name is "John" and marks are 30
  When student is saved
  Then student result should be "FAIL"

Scenario: Student passes when marks are 35 or more
  Given student name is "Alice" and marks are 80
  When student is saved
  Then student result should be "PASS"