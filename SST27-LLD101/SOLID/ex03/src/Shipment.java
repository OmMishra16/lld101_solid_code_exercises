public class Shipment {
    private ShippingStrategy shippingStrategy;
    private double weightKg;

    public Shipment(ShippingStrategy shippingStrategy, double weightKg) {
        this.shippingStrategy = shippingStrategy;
        this.weightKg = weightKg;
    }

    public double calculateCost() {
        return shippingStrategy.calculateCost(weightKg);
    }
}