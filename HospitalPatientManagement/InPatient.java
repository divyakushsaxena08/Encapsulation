class InPatient extends Patient {
    public InPatient(int id, String name, int age) {
        super(id, name, age);
    }

    public double calculateBill() {
        return 5000;
    }
}