package Task10;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        ArrayList<Employee> employees = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String type = scanner.next();
            String name = scanner.next();
            double baseSalary = scanner.nextDouble();

            if (type.equals("E")) {
                employees.add(new Employee(name, baseSalary));
            } else if (type.equals("D")) {
                int overtimeHours = scanner.nextInt();
                employees.add(new Developer(name, baseSalary, overtimeHours));
            } else if (type.equals("T")) {
                int bugsFound = scanner.nextInt();
                employees.add(new Tester(name, baseSalary, bugsFound));
            }
        }

        for (int i = 0; i < employees.size(); i++) {
            Employee emp = employees.get(i);

            System.out.println(emp.getName() + " - Bonus: " + emp.calculateBonus());

            if (emp instanceof Developer) {
                System.out.println("Tang khoa hoc AWS");
            } else if (emp instanceof Tester) {
                System.out.println("Tang Tool Test");
            }

            if (i < employees.size() - 1) {
                System.out.println();
            }
        }

        scanner.close();
    }
}