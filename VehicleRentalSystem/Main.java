public class Main {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Car("C101", 1000, "POL123"),
            new Bike("B101", 300),
            new Truck("T101", 2000)
        };

        for (Vehicle v : vehicles) {
            System.out.println("Rental Cost: " + v.calculateRentalCost(5));

            Insurable i = (Insurable) v;
            System.out.println("Insurance: " + i.calculateInsurance());
        }
    }
}