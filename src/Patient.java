import java.util.Locale;

public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        this.diagnosis = isValidText(diagnosis) ? diagnosis : "Not assigned";
        this.outstandingBalance = isValidBalance(outstandingBalance) ? outstandingBalance : 0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public boolean setDiagnosis(String diagnosis) {
        if (!isValidText(diagnosis)) {
            return false;
        }
        this.diagnosis = diagnosis;
        return true;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidAmount(amount) || !Double.isFinite(outstandingBalance + amount)) {
            return false;
        }
        outstandingBalance += amount;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidAmount(amount) || amount > outstandingBalance) {
            return false;
        }
        outstandingBalance -= amount;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println("Patient #" + id);
        System.out.println("  Name: " + getName());
        System.out.println("  Age: " + getAge());
        System.out.println("  Diagnosis: " + diagnosis);
        System.out.println("  Balance: " + String.format(Locale.US, "%.2f", outstandingBalance));
    }

    private static boolean isValidText(String text) {
        return text != null && !text.isBlank();
    }

    private static boolean isValidBalance(double balance) {
        return Double.isFinite(balance) && balance >= 0;
    }

    private static boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    @Override
    public String toString() {
        return "Patient - " + super.toString() + ", Diagnosis: " + diagnosis
                + ", Balance: " + String.format(Locale.US, "%.2f", outstandingBalance);
    }
}
