public class HospitalTest {
    private static int failed = 0;

    public static void main(String[] args) {
        Patient patient = new Patient("Test Patient", 30, "Flu", 5000);
        Doctor doctor = new Doctor("Test Doctor", 40, "Surgery", 1000);
        check("Unique IDs", patient.getId() != doctor.getId());

        Patient badPatient = new Patient(null, 121, " ", Double.NaN);
        check("Patient constructor defaults", badPatient.getName().equals("Unknown")
                && badPatient.getAge() == 0 && badPatient.getDiagnosis().equals("Not assigned")
                && badPatient.getOutstandingBalance() == 0);
        Doctor badDoctor = new Doctor(" ", -1, null, -5);
        check("Doctor constructor defaults", badDoctor.getName().equals("Unknown")
                && badDoctor.getAge() == 0 && badDoctor.getSpecialization().equals("Not assigned")
                && badDoctor.getSalary() == 0);
        check("Invalid setters rejected", !doctor.setName("") && !doctor.setAge(121)
                && !doctor.setSalary(-1) && !doctor.setSalary(Double.POSITIVE_INFINITY)
                && !doctor.setSpecialization(" ") && !patient.setDiagnosis(null));
        check("State preserved after invalid setters", doctor.getName().equals("Test Doctor")
                && doctor.getAge() == 40 && doctor.getSalary() == 1000
                && doctor.getSpecialization().equals("Surgery") && patient.getDiagnosis().equals("Flu"));

        check("Charge 2000: 5000 -> 7000", patient.addCharge(2000) && patient.getOutstandingBalance() == 7000);
        check("Pay 3000: 7000 -> 4000", patient.payBill(3000) && patient.getOutstandingBalance() == 4000);
        check("Pay 5000 from 4000 rejected", !patient.payBill(5000) && patient.getOutstandingBalance() == 4000);

        double[] badAmounts = {0, -1, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY};
        boolean allRejected = true;
        for (int i = 0; i < badAmounts.length; i++) {
            if (patient.addCharge(badAmounts[i]) || patient.payBill(badAmounts[i])) {
                allRejected = false;
            }
        }
        check("Zero, negative, nonfinite rejected", allRejected && patient.getOutstandingBalance() == 4000);

        Patient rich = new Patient("Rich", 50, "Flu", Double.MAX_VALUE);
        check("Charge cannot overflow balance", !rich.addCharge(Double.MAX_VALUE)
                && rich.getOutstandingBalance() == Double.MAX_VALUE);

        Appointment appointment = new Appointment(patient, doctor, "2027-01-11", " ", "204");
        doctor.setSpecialization("Neurology");
        check("Appointment shows updated doctor", appointment.toString().contains("Neurology"));
        check("Blank appointment time gets default", appointment.toString().contains("Time: Not assigned"));

        System.out.println(failed == 0 ? "All tests passed" : "Failed: " + failed);
    }

    private static void check(String name, boolean passed) {
        System.out.println((passed ? "PASS: " : "FAIL: ") + name);
        if (!passed) {
            failed++;
        }
    }
}
