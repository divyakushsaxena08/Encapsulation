class CarRide extends VehicleRide {
    public CarRide(String id, String driver, double rate) {
        super(id, driver, rate);
    }

    public double calculateFare(double distance) {
        return distance * ratePerKm;
    }
}