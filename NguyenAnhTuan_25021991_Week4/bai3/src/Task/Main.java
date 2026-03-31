package Task;

import Task.model.*;
import Task.behavior.*;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Employee> employees = new ArrayList<>();
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            String type = sc.next();
            String id = sc.next();
            String name = sc.next();
            double baseSalary = sc.nextDouble();

            if (type.equals("O")) {
                employees.add(new OfficeWorker(id, name, baseSalary));
            } else if (type.equals("T")) {
                int overtime = sc.nextInt();
                employees.add(new Technician(id, name, baseSalary, overtime));
            }
        }

        double totalPay = 0;
        for (Employee e : employees) {
            double pay = e.calculatePay();
            totalPay += pay;
            System.out.println(e.getName() + " - Pay: " + pay);
            e.work();
            System.out.println();
        }

        System.out.println("Total Pay = " + totalPay);
        sc.close();
    }
}