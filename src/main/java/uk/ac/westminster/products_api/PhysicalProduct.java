package uk.ac.westminster.products_api;

public class PhysicalProduct extends Product
implements Discountable {

    private double discountedPrice;
    private double weightKg;
    private String dimensions;

    public PhysicalProduct() {

    }

    public PhysicalProduct(Long id, String name, double price, double weightKg, String dimensions) {
        super (id, name, price);
        this.weightKg = weightKg;
        this.dimensions = dimensions;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public String getDimensions() {
        return dimensions;
    }

    @Override
    public String getSummary() {
        return "Weight: " + getName() + "| Weight: " + weightKg;
    }

    @Override
    public void applyDiscount (double rate) {
        double capped = Math.min(rate, 0.20);

    }

    @Override
    public double getDicountedPrice() {
        return 0.20;
    }
}
