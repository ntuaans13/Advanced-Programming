package Task;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter integer a: ");
            int a = scanner.nextInt();

            System.out.print("Enter integer b: ");
            int b = scanner.nextInt();

            int result = a / b;
            System.out.println("Result (a / b) = " + result);

        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid integer.");
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            System.out.println("Program finished.");
            scanner.close();
        }
    }
}