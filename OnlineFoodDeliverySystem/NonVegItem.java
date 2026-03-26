class NonVegItem extends FoodItem {

    public NonVegItem(String name, double price, int qty) {
        super(name, price, qty);
    }

    public double calculateTotalPrice() {
        return price * quantity + 50; // extra charge
    }
}