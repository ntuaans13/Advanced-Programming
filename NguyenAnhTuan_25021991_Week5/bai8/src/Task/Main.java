package Task;

import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter file path: ");
            String fileName = scanner.nextLine();

            System.out.print("Enter number of integers (n): ");
            int n = scanner.nextInt();

            scanner.nextLine();

            try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(fileName))) {
                System.out.println("Enter " + n + " integers:");
                for (int i = 0; i < n; i++) {
                    int num = scanner.nextInt();
                    dos.writeInt(num);
                }
                scanner.nextLine();
            }

            System.out.println("\n--- Reading data from " + fileName + " ---");
            try (DataInputStream dis = new DataInputStream(new FileInputStream(fileName))) {
                while (true) {
                    try {
                        int value = dis.readInt();
                        System.out.println("Read value: " + value);
                    } catch (EOFException e) {
                        break;
                    }
                }
            }

        } catch (IOException e) {
            System.err.println("I/O Error: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("Program finished.");
        }
    }
}