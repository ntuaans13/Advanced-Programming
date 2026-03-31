package Task6;

import java.util.Scanner;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        // Tạo mảng đơn hàng (Up-casting)
        Product[] order = new Product[n];
        double totalAmount = 0;

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            char type = line.charAt(0);

            // Tách tên sản phẩm
            int firstQuote = line.indexOf('"');
            int lastQuote = line.lastIndexOf('"');
            String name = line.substring(firstQuote + 1, lastQuote);

            // Tách các thông số phía sau
            String[] data = line.substring(lastQuote + 1).trim().split("\\s+");

            if (type == 'E') {
                double price = Double.parseDouble(data[0]);
                double warranty = Double.parseDouble(data[1]);
                order[i] = new Electronics(name, price, warranty);
            } else if (type == 'F') {
                double price = Double.parseDouble(data[0]);
                LocalDate expDate = LocalDate.parse(data[1]);
                order[i] = new Food(name, price, expDate);
            }
        }

        for (Product p : order) {
            double finalPrice = p.getFinalPrice();
            totalAmount += finalPrice;
            System.out.println(p.getName() + " - " + p.getType() + " - " + finalPrice);
        }

        System.out.println("Total = " + totalAmount);

        sc.close();
    }
}