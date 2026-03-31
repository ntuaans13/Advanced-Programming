package Task8.model;

public abstract class Robot {
    private int id;
    private String modelName;
    private int batteryLevel;

    public Robot(int id, String modelName) {
        this.id = id;
        this.modelName = modelName;
        this.batteryLevel = 0;
    }

    public void chargeBattery() {
        this.batteryLevel = 100;
    }

    public final void showIdentity() {
        System.out.println("ID: " + id + ", Model: " + modelName);
    }

    public abstract void performMainTask();

    public String getModelName() {
        return modelName;
    }
}
