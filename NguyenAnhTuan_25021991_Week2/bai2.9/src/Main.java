import java.util.Scanner;

public class Main {
    private static product createProduct(Scanner sc) {
        String name = sc.next();
        double price = sc.nextDouble();
        int quantity = sc.nextInt();
        double discount = sc.nextDouble();
        return new product(name, price, quantity, discount);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        product p1 = createProduct(sc);
        product p2 = createProduct(sc);

        p1.sell(sc.nextInt());
        p2.sell(sc.nextInt());

        System.out.println(p1.calculateFinalPrice());
        System.out.println(p2.calculateFinalPrice());

        product.updateTaxRate(0.08);
        System.out.println(p1.calculateFinalPrice());
        System.out.println(p2.calculateFinalPrice());

        p1.updateDiscount(10.0);
        System.out.println(p1.calculateFinalPrice());
        System.out.println(p2.calculateFinalPrice());

        System.out.println(product.getTotalRevenue());

        sc.close();
    }
}
