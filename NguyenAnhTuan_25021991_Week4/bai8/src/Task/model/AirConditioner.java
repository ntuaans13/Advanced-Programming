package Task.model;

import Task.behavior.*;

public class AirConditioner extends Device implements WifiConnectable {
    public AirConditioner(String id, String name) {
        super(id, name);
    }

    @Override
    public void connectToWifi() {
        System.out.println(name + " connected to wifi");
    }
}
