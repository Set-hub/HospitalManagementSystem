import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient[] patients = new Patient[3];
        patients[0] = new Patient("Aigerim Sadykova", 34, "Migraine", 5000);
        patients[1] = new Patient("Daniyar Omarov", 52, "Hypertension", 12000);
        patients[2] = new Patient();
        patients[2].setName("Timur Akhmetov");
        patients[2].setAge(19);
        patients[2].setDiagnosis("Sprained ankle");

        Doctor[] doctors = new Doctor[3];
        doctors[0] = new Doctor("Saule Nurlanova", 45, "Cardiology", 650000);
        doctors[1] = new Doctor("Marat Iskakov", 39, "Traumatology", 580000);
        doctors[2] = new Doctor();
        doctors[2].setName("Elena Kim");
        doctors[2].setAge(41);
        doctors[2].setSpecialization("General medicine");
        doctors[2].setSalary(600000);

        Department[] departments = {
                new Department("Therapy", new Doctor[]{doctors[0], doctors[2]}),
                new Department("Surgery", new Doctor[]{doctors[1]})
        };

        Appointment[] appointments = {
                new Appointment(patients[0], doctors[2], "2027-01-11", "09:30", "204"),
                new Appointment(patients[1], doctors[0], "2027-01-11", "11:00", "310"),
                new Appointment(patients[2], doctors[1], "2027-01-12", "14:15", "105")
        };

        Person[] people = new Person[patients.length + doctors.length];
        for (int i = 0; i < patients.length; i++) {
            people[i] = patients[i];
        }
        for (int i = 0; i < doctors.length; i++) {
            people[patients.length + i] = doctors[i];
        }

        System.out.println("----- HOSPITAL MANAGEMENT SYSTEM -----");

        System.out.println("\nAll people (overridden displayInfo):");
        for (int i = 0; i < people.length; i++) {
            people[i].displayInfo();
        }

        System.out.println("\nAppointment before the doctor's specialization changes:");
        appointments[0].displayInfo();
        doctors[2].setSpecialization("Neurology");
        System.out.println("The same appointment after the change:");
        appointments[0].displayInfo();

        showInvalidData();

        runMenu(patients, doctors, departments, appointments, people);
    }

    private static void showInvalidData() {
        System.out.println("\nInvalid constructor values are replaced with defaults:");
        Patient patient = new Patient(" ", 121, "", -100);
        Doctor doctor = new Doctor(null, -1, " ", -5);
        System.out.println(patient);
        System.out.println(doctor);

        System.out.println("Invalid setter values are rejected:");
        System.out.println("setName(\"\"): " + doctor.setName(""));
        System.out.println("setAge(121): " + doctor.setAge(121));
        System.out.println("setSalary(-5): " + doctor.setSalary(-5));
        System.out.println(doctor);
    }

    private static void runMenu(Patient[] patients, Doctor[] doctors, Department[] departments,
                                Appointment[] appointments, Person[] people) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        boolean running = true;
        while (running) {
            printMenu();
            if (!scanner.hasNext()) {
                break;
            }
            int choice = readInt(scanner);
            System.out.println();

            switch (choice) {
                case 1:
                    for (int i = 0; i < patients.length; i++) {
                        patients[i].displayInfo();
                    }
                    break;
                case 2:
                    for (int i = 0; i < doctors.length; i++) {
                        doctors[i].displayInfo();
                    }
                    break;
                case 3:
                    for (int i = 0; i < departments.length; i++) {
                        departments[i].displayInfo();
                    }
                    break;
                case 4:
                    for (int i = 0; i < appointments.length; i++) {
                        appointments[i].displayInfo();
                    }
                    break;
                case 5:
                    findPerson(scanner, people);
                    break;
                case 6:
                    chargePatient(scanner, patients);
                    break;
                case 7:
                    payPatientBill(scanner, patients);
                    break;
                case 8:
                    updateSpecialization(scanner, doctors);
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Error: enter a menu number from 0 to 8.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and their doctors");
        System.out.println("4 - Display appointments and their details");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
        System.out.print("Choose: ");
    }

    private static void findPerson(Scanner scanner, Person[] people) {
        System.out.print("Person ID: ");
        Person person = findById(people, readInt(scanner));
        if (person == null) {
            System.out.println("Error: person not found.");
            return;
        }
        person.displayInfo();
    }

    private static void chargePatient(Scanner scanner, Patient[] patients) {
        System.out.print("Patient ID: ");
        Patient patient = (Patient) findById(patients, readInt(scanner));
        if (patient == null) {
            System.out.println("Error: patient not found.");
            return;
        }
        System.out.print("Charge amount: ");
        if (patient.addCharge(readDouble(scanner))) {
            System.out.println("Success: charge added.");
        } else {
            System.out.println("Error: charge rejected, the amount must be a positive number.");
        }
        System.out.println(patient);
    }

    private static void payPatientBill(Scanner scanner, Patient[] patients) {
        System.out.print("Patient ID: ");
        Patient patient = (Patient) findById(patients, readInt(scanner));
        if (patient == null) {
            System.out.println("Error: patient not found.");
            return;
        }
        System.out.print("Payment amount: ");
        if (patient.payBill(readDouble(scanner))) {
            System.out.println("Success: payment accepted.");
        } else {
            System.out.println("Error: payment rejected, the amount must be positive and not exceed the balance.");
        }
        System.out.println(patient);
    }

    private static void updateSpecialization(Scanner scanner, Doctor[] doctors) {
        System.out.print("Doctor ID: ");
        Doctor doctor = (Doctor) findById(doctors, readInt(scanner));
        if (doctor == null) {
            System.out.println("Error: doctor not found.");
            return;
        }
        System.out.print("New specialization: ");
        String specialization = scanner.hasNextLine() ? scanner.nextLine() : "";
        if (doctor.setSpecialization(specialization)) {
            System.out.println("Success: specialization updated.");
        } else {
            System.out.println("Error: specialization must not be blank.");
        }
        System.out.println(doctor);
    }

    private static Person findById(Person[] people, int id) {
        for (int i = 0; i < people.length; i++) {
            if (people[i].hasId(id)) {
                return people[i];
            }
        }
        return null;
    }


    private static int readInt(Scanner scanner) {
        int value = -1;
        if (scanner.hasNextInt()) {
            value = scanner.nextInt();
        } else if (scanner.hasNext()) {
            scanner.next();
        }
        skipRestOfLine(scanner);
        return value;
    }

    private static double readDouble(Scanner scanner) {
        double value = Double.NaN;
        if (scanner.hasNextDouble()) {
            value = scanner.nextDouble();
        } else if (scanner.hasNext()) {
            scanner.next();
        }
        skipRestOfLine(scanner);
        return value;
    }

    private static void skipRestOfLine(Scanner scanner) {
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }
}
