package Task5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        Employee[] employees = new Employee[n];
        for (int i = 0; i < n; ++i) {
            String line = sc.nextLine();
            char type = line.charAt(0);
            int firstQuote = line.indexOf('"');
            int lastQuote = line.lastIndexOf('"');
            // Cắt từ vị trí sau dấu " đầu tiên đến trước dấu " cuối cùng
            String name = line.substring(firstQuote + 1, lastQuote);

            // 4. Tách các con số ở phần đuôi
            // Lấy phần chuỗi đứng sau dấu ngoặc kép cuối cùng, xóa khoảng trắng thừa
            String remainingNumbers = line.substring(lastQuote + 1).trim();
            // Cắt thành mảng các số dựa trên dấu cách
            String[] numbers = remainingNumbers.split("\\s+");

            // 5. Phân loại và khởi tạo đối tượng tương ứng
            if (type == 'F') {
                double baseSalary = Double.parseDouble(numbers[0]);
                double bonus = Double.parseDouble(numbers[1]);
                double penalty = Double.parseDouble(numbers[2]);

                employees[i] = new FullTimeEmployee(name, baseSalary, bonus, penalty);

            } else if (type == 'P') {
                double workingHours = Double.parseDouble(numbers[0]);
                double hourlyRate = Double.parseDouble(numbers[1]);

                employees[i] = new PartTimeEmployee(name, workingHours, hourlyRate);
            }
        }
        for (int i = 0; i < n; ++i) {
            System.out.println(
                    employees[i].getName() + " - " + employees[i].getType() + " - " + employees[i].getSalary());
        }
        sc.close();
    }
}