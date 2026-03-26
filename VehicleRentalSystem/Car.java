class Car extends Vehicle implements Insurable {
    private String insurancePolicyNumber;

    public Car(String num, double rate, String policy) {
        super(num, "Car", rate);
        this.insurancePolicyNumber = policy;
    }

    public double calculateRentalCost(int days) {
        return days * rentalRate;
    }

    public double calculateInsurance() {
        return 500;
    }

    public String getInsuranceDetails() {
        return "Car Insurance Policy: " + insurancePolicyNumber;
    }
}