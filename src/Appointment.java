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

    public AppointmentDetails getDetails() {
        return details;
    }

    public void displayInfo() {
        System.out.println("Appointment:");
        if (patient != null) {
            System.out.println("  Patient [" + patient.getShortTag() + "]: " + patient.getName()
                    + " (ID: " + patient.getId() + ", Diagnosis: " + patient.getDiagnosis() + ")");
        }
        if (doctor != null) {
            System.out.println("  Doctor: " + doctor.getName()
                    + " (ID: " + doctor.getId() + ", Specialization: " + doctor.getSpecialization() + ")");
        }
        details.displayInfo();
    }
}