package Task6;

public class Electronics extends Product {
    private double warrantyFee = 0.0;

    public Electronics(String name, double originalPrice, double warrantyFee) {
        super(name, originalPrice);
        this.warrantyFee = warrantyFee;
    }

    @Override
    public String getType() {
        return "Electronics";
    }

    @Override
    public double getFinalPrice() {
        return originalPrice + (originalPrice * 0.1) + warrantyFee;
    }
}