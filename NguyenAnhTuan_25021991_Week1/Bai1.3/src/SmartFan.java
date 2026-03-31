public class SmartFan {
    private String brand = "Xiaomi";                //Static    
    private boolean isPowerOn = false;              //Static
    private int speedLevel = 0; // Mức từ 1 đến 3   //Static

    public void turnOn() { //Behavior
        this.isPowerOn = true;
    }

    public void turnOff() { //Behavior
        this.isPowerOn = false;
        this.speedLevel = 0;
    }

    public void setSpeed(int newSpeed) { //Behavior
        // Chỉ đổi tốc độ nếu quạt đang bật
        if (this.isPowerOn == true) { 
            this.speedLevel = newSpeed;
        }
    }

    public static void main(String[] args) {
        SmartFan livingRoomFan = new SmartFan(); //Identity
        livingRoomFan.turnOn();
        livingRoomFan.setSpeed(2);

        SmartFan bedroomFan = new SmartFan();
        bedroomFan.setSpeed(3); 
        bedroomFan.turnOn();
    }
}
