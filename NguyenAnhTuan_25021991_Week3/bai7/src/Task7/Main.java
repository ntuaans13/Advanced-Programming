package Task7;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNext()) {
            String roomType = scanner.next();
            int nights = scanner.nextInt();

            Room room = null;

            if (roomType.equalsIgnoreCase("S")) {
                room = new StandardRoom();
            } else if (roomType.equalsIgnoreCase("V")) {
                room = new VipRoom();
            }

            double totalPayment = room.totalPrice(nights);
            System.out.println((long) totalPayment);
        }

        scanner.close();
    }
}