abstract class Patient {
    protected int patientId;
    protected String name;
    protected int age;

    public Patient(int id, String name, int age) {
        this.patientId = id;
        this.name = name;
        this.age = age;
    }

    abstract double calculateBill();

    public void getPatientDetails() {
        System.out.println(name + " (" + age + ")");
    }
}