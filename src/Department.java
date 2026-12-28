public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        this.name = isValidText(name) ? name : "Not assigned";
        this.doctors = doctors != null ? doctors.clone() : new Doctor[0];
    }

    public String getName() {
        return name;
    }

    public boolean setName(String name) {
        if (!isValidText(name)) {
            return false;
        }
        this.name = name;
        return true;
    }

    public void displayInfo() {
        System.out.println("Department: " + name);
        for (int i = 0; i < doctors.length; i++) {
            System.out.println("  " + doctors[i]);
        }
    }

    private static boolean isValidText(String text) {
        return text != null && !text.isBlank();
    }

    @Override
    public String toString() {
        return "Department: " + name + ", Doctors: " + doctors.length;
    }
}
