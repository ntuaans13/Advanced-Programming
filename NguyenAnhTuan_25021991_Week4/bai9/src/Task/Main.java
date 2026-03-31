package Task;

import java.util.Scanner;

import Task.model.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Warehouse<Food> foodStorage = new Warehouse<>();
        Warehouse<ElectronicDevice> electronicStorage = new Warehouse<>();

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            String type = sc.next();
            String id = sc.next();
            String name = sc.next();

            if (type.equals("F")) {
                String expiry = sc.next();
                foodStorage.addProduct(new Food(id, name, expiry));
            } else if (type.equals("E")) {
                int warranty = sc.nextInt();
                electronicStorage.addProduct(new ElectronicDevice(id, name, warranty));
            }
        }

        System.out.println("\nKho thuc pham:");
        foodStorage.inventory();

        System.out.println("\nKho Dien tu:");
        electronicStorage.inventory();

        sc.close();
    }
}