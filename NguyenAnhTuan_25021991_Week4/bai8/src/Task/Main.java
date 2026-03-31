package Task;

import Task.model.*;
import Task.behavior.*;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Device> hub = new ArrayList<>();

        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            String type = sc.next();
            String id = sc.next();
            String name = sc.next();

            switch (type) {
                case "L":
                    hub.add(new SmartLight(id, name));
                    break;
                case "AC":
                    hub.add(new AirConditioner(id, name));
                    break;
                case "S":
                    hub.add(new SmartSpeaker(id, name));
                    break;
                case "C":
                    hub.add(new AutomaticCurtain(id, name));
                    break;
            }
        }

        System.out.println("\nTurn Off All Devices:");
        for (Device d : hub) {
            d.turnOff();
        }

        System.out.println("\nSetup Wifi:");
        for (Device d : hub) {
            if (d instanceof WifiConnectable) {
                ((WifiConnectable) d).connectToWifi();
            }
        }

        sc.close();
    }
}