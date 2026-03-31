package Task.model;

public abstract class Device {
    protected String id;
    protected String name;
    protected boolean isOn;

    public Device(String id, String name) {
        this.id = id;
        this.name = name;
        this.isOn = true;
    }

    public void turnOn() {
        this.isOn = true;
        System.out.println(name + "turned on");
    }

    public void turnOff() {
        this.isOn = false;
        System.out.println(name + " turned off");
    }

    public String getName() {
        return name;
    }
}