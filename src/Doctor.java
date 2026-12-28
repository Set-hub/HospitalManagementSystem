import java.util.Locale;

public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        this.specialization = "Not assigned";
        this.salary = 0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = isValidText(specialization) ? specialization : "Not assigned";
        this.salary = isValidSalary(salary) ? salary : 0;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    public boolean setSpecialization(String specialization) {
        if (!isValidText(specialization)) {
            return false;
        }
        this.specialization = specialization;
        return true;
    }

    public boolean setSalary(double salary) {
        if (!isValidSalary(salary)) {
            return false;
        }
        this.salary = salary;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println("Doctor #" + id);
        System.out.println("  Name: " + getName());
        System.out.println("  Age: " + getAge());
        System.out.println("  Specialization: " + specialization);
        System.out.println("  Salary: " + String.format(Locale.US, "%.2f", salary));
    }

    private static boolean isValidText(String text) {
        return text != null && !text.isBlank();
    }

    private static boolean isValidSalary(double salary) {
        return Double.isFinite(salary) && salary >= 0;
    }

    @Override
    public String toString() {
        return "Doctor - " + super.toString() + ", Specialization: " + specialization
                + ", Salary: " + String.format(Locale.US, "%.2f", salary);
    }
}
