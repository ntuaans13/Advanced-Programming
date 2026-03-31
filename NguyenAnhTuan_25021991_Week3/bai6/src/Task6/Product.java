package Task6;

public abstract class Product {
    protected String name;
    protected double originalPrice;

    public Product(String name, double originalPrice) {
        this.name = name;
        this.originalPrice = originalPrice;
    }

    public String getName() {
        return name;
    }

    public abstract String getType();

    public abstract double getFinalPrice();
}