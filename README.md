# HospitalManagementSystem

Java console app for OOP Assignment 2.

## Run
Open in IntelliJ IDEA and run `src/Main.java`.
Menu: `1` patients, `2` doctors, `3` departments, `4` appointments, `5` find by ID, `6` add charge, `7` pay bill, `8` change specialization, `0` exit.

UML diagram: `docs/uml.png`.

## Tests

| Scenario | Input | Expected | Actual |
| --- | --- | --- | --- |
| Create objects | Run `Main` | Unique IDs | IDs 1–6 |
| Invalid fields | Empty constructor / bad values | Safe defaults or unchanged | OK |
| Charge 2000 | `6`, ID `1`, `2000` | `7000` | `7000.0` |
| Pay 3000 | `7`, ID `1`, `3000` | `4000` | `4000.0` |
| Overpay 5000 | `7`, ID `1`, `5000` | Rejected | Rejected, `4000.0` |
| Zero/negative amount | `6`/`7`, `0` or `-100` | Rejected | Rejected |
| Change specialization | `8`, ID `4`, `Neurology` -> `4` | Shows `Neurology` | Updated |
| Show dept/appointment | `3`, `4` | Linked data | OK |
| Bad ID / text input | `5`, `99` / `abc` | Error, no crash | OK |
| Exit | `0` | Stops | OK |