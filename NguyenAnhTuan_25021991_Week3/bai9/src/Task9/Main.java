package Task9;

import Task9.model.*;
import Task9.behavior.*;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        List<IPayable> payableList = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String type = scanner.next();

            if (type.equals("S")) {
                String id = scanner.next();
                String name = scanner.next();
                int hours = scanner.nextInt();
                double rate = scanner.nextDouble();

                payableList.add(new PartTimeStaff(id, name, hours, rate));

            } else if (type.equals("I")) {
                String itemName = scanner.next();
                int quantity = scanner.nextInt();
                double price = scanner.nextDouble();

                payableList.add(new Invoice(itemName, quantity, price));
            }
        }

        double totalCompanyPayment = 0;

        for (IPayable item : payableList) {
            double payment = item.getPaymentAmount();
            totalCompanyPayment += payment;

            if (item instanceof PartTimeStaff) {
                PartTimeStaff staff = (PartTimeStaff) item;
                System.out.println("PartTimeStaff " + staff.getName() + " - Payment: " + payment);
            } else if (item instanceof Invoice) {
                Invoice invoice = (Invoice) item;
                System.out.println("Invoice " + invoice.getItemName() + " - Payment: " + payment);
            }
        }

        System.out.println("Total Payment: " + totalCompanyPayment);

        scanner.close();
    }
}