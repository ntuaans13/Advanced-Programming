package Task8;

import Task8.model.*;
import Task8.behavior.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        Robot[] robots = new Robot[n];

        for (int i = 0; i < n; i++) {
            String type = scanner.next();
            int id = scanner.nextInt();
            String modelName = scanner.next();

            if (type.equals("DR")) {
                robots[i] = new DroneRobot(id, modelName);
            } else if (type.equals("FR")) {
                robots[i] = new FishRobot(id, modelName);
            } else {
                robots[i] = new AmphibiousRobot(id, modelName);
            }
        }

        for (int i = 0; i < n; i++) {
            Robot r = robots[i];

            r.performMainTask();

            if (r instanceof Flyable) {
                Flyable f = (Flyable) r;
                f.fly();
            }

            if (r instanceof Swimmable) {
                Swimmable s = (Swimmable) r;
                s.swim();
            }

            if (r instanceof GPS) {
                if (r instanceof DroneRobot) {
                    GPS s = (GPS) r;
                    s.getCoordinates();
                }
            }
            System.out.println();
        }
        scanner.close();
    }
}