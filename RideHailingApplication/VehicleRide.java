abstract class VehicleRide {
    protected String vehicleId;
    protected String driverName;
    protected double ratePerKm;

    public VehicleRide(String id, String driver, double rate) {
        this.vehicleId = id;
        this.driverName = driver;
        this.ratePerKm = rate;
    }

    abstract double calculateFare(double distance);

    public void getVehicleDetails() {
        System.out.println(driverName + " driving " + vehicleId);
    }
}