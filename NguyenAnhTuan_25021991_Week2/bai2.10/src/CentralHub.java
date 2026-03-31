public class CentralHub {
    public void registerDevice(SmartLight light) {
        System.out.println("[HUB] is connecting to device: " + light.getName());
    }
}
