public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        this.specialization = "Not assigned";
        this.salary = 0.0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        if (isValidSpecialization(specialization)) {
            this.specialization = specialization.trim();
        } else {
            this.specialization = "Not assigned";
        }
        if (isValidSalary(salary)) {
            this.salary = salary;
        } else {
            this.salary = 0.0;
        }
    }

    private boolean isValidSpecialization(String specialization) {
        return specialization != null && !specialization.isBlank();
    }

    private boolean isValidSalary(double salary) {
        return Double.isFinite(salary) && salary >= 0.0;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        if (isValidSpecialization(specialization)) {
            this.specialization = specialization.trim();
        }
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (isValidSalary(salary)) {
            this.salary = salary;
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("Doctor | ID: " + id
                + " | Name: " + getName()
                + " | Age: " + getAge()
                + " | Specialization: " + specialization
                + " | Salary: " + salary);
    }

    @Override
    public String toString() {
        return "Doctor{id=" + id + ", name='" + getName() + "', age=" + getAge()
                + ", specialization='" + specialization + "', salary=" + salary + "}";
    }
}