public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0.0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        if (isValidDiagnosis(diagnosis)) {
            this.diagnosis = diagnosis.trim();
        } else {
            this.diagnosis = "Not assigned";
        }
        if (isValidNonNegative(outstandingBalance)) {
            this.outstandingBalance = outstandingBalance;
        } else {
            this.outstandingBalance = 0.0;
        }
    }

    private boolean isValidDiagnosis(String diagnosis) {
        return diagnosis != null && !diagnosis.isBlank();
    }

    private boolean isValidNonNegative(double value) {
        return Double.isFinite(value) && value >= 0.0;
    }

    private boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0.0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        if (isValidDiagnosis(diagnosis)) {
            this.diagnosis = diagnosis.trim();
        }
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        double newBalance = this.outstandingBalance + amount;
        if (!Double.isFinite(newBalance)) {
            return false;
        }
        this.outstandingBalance = newBalance;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidAmount(amount) || amount > this.outstandingBalance) {
            return false;
        }
        this.outstandingBalance -= amount;
        return true;
    }

    String getShortTag() {
        return "PAT-" + id;
    }

    @Override
    public void displayInfo() {
        System.out.println("Patient [" + getShortTag() + "] | ID: " + id
                + " | Name: " + getName()
                + " | Age: " + getAge()
                + " | Diagnosis: " + diagnosis
                + " | Balance: " + outstandingBalance);
    }

    @Override
    public String toString() {
        return "Patient{id=" + id + ", name='" + getName() + "', age=" + getAge()
                + ", diagnosis='" + diagnosis + "', outstandingBalance=" + outstandingBalance + "}";
    }
}