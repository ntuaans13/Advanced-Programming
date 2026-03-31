package Task;

import Task.model.*;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Student> studentList = new ArrayList<>();

        System.out.print("Enter file path to save data: ");
        String filePath = scanner.nextLine();

        // --- INPUT PHASE ---
        System.out.println("Enter student details (Type 'END' as ID to stop):");
        while (true) {
            System.out.print("Student ID: ");
            String id = scanner.nextLine();
            if (id.equalsIgnoreCase("END"))
                break;

            System.out.print("Name: ");
            String name = scanner.nextLine();

            System.out.print("GPA: ");
            double gpa = Double.parseDouble(scanner.nextLine());

            studentList.add(new Student(id, name, gpa));
        }

        // --- WRITE PHASE ---
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(studentList);
            System.out.println("Successfully saved " + studentList.size() + " students.");
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }

        // --- READ PHASE ---
        System.out.println("\n--- Reading Data from File ---");
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            // Read the entire list back
            @SuppressWarnings("unchecked")
            List<Student> savedList = (List<Student>) ois.readObject();

            for (Student s : savedList) {
                System.out.println(s);
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: File not found.");
        } catch (EOFException e) {
            System.err.println("Error: Unexpected end of file.");
        } catch (ClassNotFoundException e) {
            System.err.println("Error: Student class not found.");
        } catch (IOException e) {
            System.err.println("I/O Error: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("Process finished.");
        }
    }
}