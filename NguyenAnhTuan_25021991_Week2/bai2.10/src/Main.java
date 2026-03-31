public class Main {
    public static void main(String[] args) {
        CentralHub hub = new CentralHub();
        SmartLight light1 = new SmartLight("L01", "Living room light", 80);
        SmartLight light2 = new SmartLight("L02", "Lamp");

        System.out.println(light1.getBrightness());
        System.out.println(light2.getBrightness());

        light2.setBrightness("ECO");
        light1.connectToHub(hub);
        light2.connectToHub(hub);

        System.out.println(light1.getBrightness());
        System.out.println(light2.getBrightness());
    }
}
