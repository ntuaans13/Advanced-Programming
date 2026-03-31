package Task;

import Task.model.*;
import Task.behavior.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            students.add(new Student(sc.next(), sc.next(), sc.nextDouble()));
        }

        students.removeIf(student -> student.getGpa() < 5.0);

        System.out.println("\nAfter removing GPA < 5.0:");
        students.forEach(student -> System.out.println(student));

        students.sort((s1, s2) -> s1.getName().compareTo(s2.getName()));

        System.out.println("\nAfter sorting by name:");
        students.forEach(student -> System.out.println(student));

        Operation<Double> add = (a, b) -> a + b;
        Operation<Double> sub = (a, b) -> a - b;
        Operation<Double> mul = (a, b) -> a * b;
        Operation<Double> div = (a, b) -> b != 0 ? a / b : 0.0;

        System.out.println("\nMath Operations Example:");
        System.out.println("10 + 5 = " + add.execute(10.0, 5.0));
        System.out.println("10 / 2 = " + div.execute(10.0, 2.0));

        sc.close();
    }
}