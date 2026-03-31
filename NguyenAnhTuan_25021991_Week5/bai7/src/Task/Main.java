package Task;

import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter source file path: ");
        String sourcePath = scanner.nextLine();
        System.out.print("Enter destination file path: ");
        String destinationPath = scanner.nextLine();

        BufferedReader reader = null;
        PrintWriter writer = null;
        int lineCount = 0;

        try {
            reader = new BufferedReader(new FileReader(sourcePath));
            writer = new PrintWriter(new FileWriter(destinationPath));

            String line;
            while ((line = reader.readLine()) != null) {
                writer.println(line);
                lineCount++;
            }

            System.out.println("Success! Total lines copied: " + lineCount);

        } catch (FileNotFoundException e) {
            File sourceFile = new File(sourcePath);
            if (!sourceFile.exists()) {
                System.err.println("Error: Source file not found.");
            } else {
                System.err.println("Error: Cannot create destination file.");
            }
        } catch (IOException e) {
            System.err.println("Error: I/O error.");
            e.printStackTrace();
        } finally {
            try {
                if (reader != null)
                    reader.close();
                if (writer != null)
                    writer.close();
                scanner.close();
            } catch (IOException e) {
                System.err.println("Error closing files: " + e.getMessage());
            }
            System.out.println("Program finished.");
        }
    }
}