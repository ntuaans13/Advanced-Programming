package Task;

import Task.model.*;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter config file path: ");
        String filePath = scanner.nextLine();

        Map<String, String> configMap = new HashMap<>();
        BufferedReader reader = null;

        try {
            reader = new BufferedReader(new FileReader(filePath));
            String line;

            // Step 1: Read and parse each line
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || !line.contains("="))
                    continue;

                String[] parts = line.split("=", 2);
                if (parts.length == 2) {
                    configMap.put(parts[0].trim(), parts[1].trim());
                }
            }

            // Step 2: Validate mandatory keys
            if (!configMap.containsKey("username")) {
                throw new InvalidConfigException("Missing mandatory key: username");
            }
            if (!configMap.containsKey("timeout")) {
                throw new InvalidConfigException("Missing mandatory key: timeout");
            }

            // Step 3: Validate number formats and constraints
            try {
                int timeout = Integer.parseInt(configMap.get("timeout"));
                if (timeout <= 0) {
                    throw new InvalidConfigException("timeout must be greater than 0");
                }

                if (configMap.containsKey("maxConnections")) {
                    int maxConn = Integer.parseInt(configMap.get("maxConnections"));
                    if (maxConn < 1) {
                        throw new InvalidConfigException("maxConnections must be at least 1");
                    }
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid number format.");
                return; // Stop execution if number format is wrong
            }

            // Success Output
            System.out.println("\n--- Configuration Details ---");
            configMap.forEach((k, v) -> System.out.println(k + " = " + v));
            System.out.println("Config loaded successfully.");

        } catch (FileNotFoundException e) {
            System.err.println("Config file not found.");
        } catch (IOException e) {
            System.err.println("I/O error.");
            e.printStackTrace();
        } catch (InvalidConfigException e) {
            System.err.println("Invalid config: " + e.getMessage());
        } finally {
            // Step 4: Always close resources
            try {
                if (reader != null)
                    reader.close();
                scanner.close();
            } catch (IOException e) {
                System.err.println("Error closing reader: " + e.getMessage());
            }
            System.out.println("Program finished.");
        }
    }
}