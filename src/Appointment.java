public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void displayInfo() {
        System.out.println("Appointment");
        System.out.println("  " + details);
        System.out.println("  " + patient);
        System.out.println("  " + doctor);
    }

    @Override
    public String toString() {
        return "Appointment: " + details + " | " + patient + " | " + doctor;
    }
}
