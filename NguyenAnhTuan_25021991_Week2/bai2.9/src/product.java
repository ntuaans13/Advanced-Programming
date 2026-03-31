public class product {
    private String name;
    private double price, discount;
    private int quantity;
    private static double taxRate = 0.1, totalRevenue = 0;

    public product(String name, double price, int quantity, double discount) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.discount = discount;
    }

    public static void updateTaxRate(double newRate) {
        taxRate = newRate;
    }

    public double calculateFinalPrice() {
        return (price - discount) * (1 + taxRate);
    }

    public void updateDiscount(double discount) {
        this.discount = discount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public void sell(int amount) {
        if (amount > quantity) {
            System.err.println("Insufficient stock");
        } else {
            quantity -= amount;
            totalRevenue += amount * calculateFinalPrice();
            System.out.println("successful sales");
        }
    }
}
