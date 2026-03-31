public class SmartLight {
    private String id, name;
    private int brightness;

    public SmartLight(String id, String name, int brightness) {
        this.id = id;
        this.name = name;
        this.brightness = brightness;
    }

    public SmartLight(String id, String name) {
        this(id, name, 50);
    }

    public void setBrightness(int brightness) {
        this.brightness = brightness;
    }

    public int getBrightness() {
        return brightness;
    }

    public String getName() {
        return name;
    }

    public void setBrightness(String preset) {
        if (preset == "MAX")
            this.setBrightness(100);
        else if (preset == "MIN")
            this.setBrightness(10);
        else
            this.setBrightness(30);
    }

    public void connectToHub(CentralHub hub) {
        hub.registerDevice(this);
    }
}
