public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        if (name != null && !name.isBlank()) {
            this.name = name.trim();
        } else {
            this.name = "General";
        }
        this.doctors = doctors != null ? doctors : new Doctor[0];
    }

    public String getName() {
        return name;
    }

    public Doctor[] getDoctors() {
        return doctors;
    }

    public void displayInfo() {
        System.out.println("Department: " + name);
        if (doctors.length == 0) {
            System.out.println("  No doctors assigned.");
            return;
        }
        for (Doctor d : doctors) {
            if (d != null) {
                System.out.print("  - ");
                d.displayInfo();
            }
        }
    }
}