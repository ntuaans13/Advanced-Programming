package Task.model;

import Task.behavior.*;

public class SmartSpeaker extends Device implements WifiConnectable, Adjustable {
    public SmartSpeaker(String id, String name) {
        super(id, name);
    }

    @Override
    public void connectToWifi() {
        System.out.println(name + " connected to wifi");
    }

    @Override
    public void adjust(int level) {
        System.out.println(name + " adjusted volume to " + level);
    }
}
