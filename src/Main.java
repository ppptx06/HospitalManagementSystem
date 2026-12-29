import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient p1 = new Patient("Alikhan Serik", 28, "Flu", 5000.0);
        Patient p2 = new Patient("Dana Nurlan", 35, "Fracture", 12000.0);
        Patient p3 = new Patient();

        Doctor d1 = new Doctor("Dr. Arman Kenzhe", 42, "Cardiology", 450000.0);
        Doctor d2 = new Doctor("Dr. Aigerim Toleu", 37, "Traumatology", 420000.0);
        Doctor d3 = new Doctor();

        Patient[] patients = {p1, p2, p3};
        Doctor[] doctors = {d1, d2, d3};

        Department dep1 = new Department("Cardiology Unit", new Doctor[]{d1});
        Department dep2 = new Department("Emergency & Trauma", new Doctor[]{d2, d3});
        Department[] departments = {dep1, dep2};

        Appointment a1 = new Appointment(p1, d1, "2026-12-30", "09:30", "204");
        Appointment a2 = new Appointment(p2, d2, "2026-12-30", "11:00", "105");
        Appointment a3 = new Appointment(p3, d3, "2026-12-31", "14:15", "301");
        Appointment[] appointments = {a1, a2, a3};

        Person[] people = {p1, p2, p3, d1, d2, d3};
        System.out.println("=== Polymorphism demo (Person[]) ===");
        for (Person person : people) {
            person.displayInfo();
        }
        System.out.println();

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            if (!scanner.hasNextInt()) {
                System.out.println("Error: Please enter a valid menu number.");
                scanner.next();
                continue;
            }
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    for (Patient p : patients) {
                        p.displayInfo();
                    }
                }
                case 2 -> {
                    for (Doctor d : doctors) {
                        d.displayInfo();
                    }
                }
                case 3 -> {
                    for (Department dep : departments) {
                        dep.displayInfo();
                    }
                }
                case 4 -> {
                    for (Appointment app : appointments) {
                        app.displayInfo();
                    }
                }
                case 5 -> {
                    System.out.print("Enter person ID: ");
                    Integer id = readInt(scanner);
                    if (id == null) {
                        System.out.println("Error: Invalid ID input.");
                        break;
                    }
                    Person found = findPersonById(people, id);
                    if (found != null) {
                        found.displayInfo();
                    } else {
                        System.out.println("Error: Person with ID " + id + " not found.");
                    }
                }
                case 6 -> {
                    System.out.print("Enter patient ID: ");
                    Integer id = readInt(scanner);
                    if (id == null) {
                        System.out.println("Error: Invalid ID input.");
                        break;
                    }
                    Patient patient = findPatientById(patients, id);
                    if (patient == null) {
                        System.out.println("Error: Patient with ID " + id + " not found.");
                        break;
                    }
                    System.out.print("Enter charge amount: ");
                    Double amount = readDouble(scanner);
                    if (amount == null) {
                        System.out.println("Error: Invalid amount input.");
                        break;
                    }
                    if (patient.addCharge(amount)) {
                        System.out.println("Success: New balance is " + patient.getOutstandingBalance());
                    } else {
                        System.out.println("Error: Charge rejected. Balance remains " + patient.getOutstandingBalance());
                    }
                }
                case 7 -> {
                    System.out.print("Enter patient ID: ");
                    Integer id = readInt(scanner);
                    if (id == null) {
                        System.out.println("Error: Invalid ID input.");
                        break;
                    }
                    Patient patient = findPatientById(patients, id);
                    if (patient == null) {
                        System.out.println("Error: Patient with ID " + id + " not found.");
                        break;
                    }
                    System.out.print("Enter payment amount: ");
                    Double amount = readDouble(scanner);
                    if (amount == null) {
                        System.out.println("Error: Invalid amount input.");
                        break;
                    }
                    if (patient.payBill(amount)) {
                        System.out.println("Success: New balance is " + patient.getOutstandingBalance());
                    } else {
                        System.out.println("Error: Payment rejected. Balance remains " + patient.getOutstandingBalance());
                    }
                }
                case 8 -> {
                    System.out.print("Enter doctor ID: ");
                    Integer id = readInt(scanner);
                    if (id == null) {
                        System.out.println("Error: Invalid ID input.");
                        break;
                    }
                    Doctor doctor = findDoctorById(doctors, id);
                    if (doctor == null) {
                        System.out.println("Error: Doctor with ID " + id + " not found.");
                        break;
                    }
                    System.out.print("Enter new specialization: ");
                    String newSpec = scanner.nextLine();
                    if (newSpec.isBlank()) {
                        System.out.println("Error: Specialization cannot be blank.");
                    } else {
                        doctor.setSpecialization(newSpec);
                        System.out.println("Success: Updated specialization to " + doctor.getSpecialization());
                    }
                }
                case 0 -> {
                    System.out.println("Exiting Hospital Management System.");
                    running = false;
                }
                default -> System.out.println("Error: Unknown menu option.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("--- Hospital Management System ---");
        System.out.println("1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and their doctors");
        System.out.println("4 - Display appointments and their details");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
        System.out.print("Choose an option: ");
    }

    private static Integer readInt(Scanner scanner) {
        if (!scanner.hasNextInt()) {
            scanner.nextLine();
            return null;
        }
        int val = scanner.nextInt();
        scanner.nextLine();
        return val;
    }

    private static Double readDouble(Scanner scanner) {
        if (!scanner.hasNextDouble()) {
            scanner.nextLine();
            return null;
        }
        double val = scanner.nextDouble();
        scanner.nextLine();
        return val;
    }

    private static Person findPersonById(Person[] people, int id) {
        for (Person p : people) {
            if (p != null && p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static Patient findPatientById(Patient[] patients, int id) {
        for (Patient p : patients) {
            if (p != null && p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static Doctor findDoctorById(Doctor[] doctors, int id) {
        for (Doctor d : doctors) {
            if (d != null && d.getId() == id) {
                return d;
            }
        }
        return null;
    }
}