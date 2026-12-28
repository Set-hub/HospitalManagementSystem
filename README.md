# Hospital Management System

A Java console application for managing patients, doctors, departments and appointments.
The menu displays them, finds a person by ID, adds charges, accepts payments and updates a doctor's specialization.

The UML class diagram is in [docs/uml-class-diagram.png](docs/uml-class-diagram.png).

## How to run

Requires JDK 11 or newer.

In IntelliJ IDEA, open the project and run `Main`. Or in a terminal, from the project root:

```
javac -d out src/*.java
java -cp out Main
```

## Tests

The menu inputs were entered in one session, from top to bottom.

| Test scenario | Input | Expected result | Actual result |
|---|---|---|---|
| Create patient and doctor objects | Start the program | Unique IDs across both subclasses | Patients 1-3, doctors 4-6 |
| Invalid name, age or salary | Start the program: blank and null names, ages 121 and -1, salary -5 | Safe constructor default or unchanged existing value | Defaults Unknown, 0 and 0.00; setters returned false, values unchanged |
| Charge 2000 to balance 5000 | 6, 1, 2000 | Balance becomes 7000 | Balance 7000.00 |
| Pay 3000 from balance 7000 | 7, 1, 3000 | Balance becomes 4000 | Balance 4000.00 |
| Pay 5000 from balance 4000 | 7, 1, 5000 | Rejected; balance unchanged | Error message, balance 4000.00 |
| Zero, negative or nonfinite amount | 6, 1, then 0; -5; NaN | Rejected; balance unchanged | Error message each time, balance 4000.00 |
| Update a doctor specialization | 8, 6, Pediatric neurology | Appointment displays updated value | Appointment shows Pediatric neurology |
| Display department / appointment | 3; 4 | Correct linked objects and owned details | Correct doctors, patients, date, time and room |
| Unknown ID or invalid menu input | 5, 99; abc; 9 | Error message; menu continues | Error message, menu shown again |
| Select Exit | 0 | Application terminates normally | Goodbye message, program ended |
