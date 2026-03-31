package Task.model;

import Task.behavior.*;

public class SmartLight extends Device implements Adjustable {
    public SmartLight(String id, String name) {
        super(id, name);
    }

    @Override
    public void adjust(int level) {
        System.out.println(name + " adjusted brightness to " + level);
    }
}
