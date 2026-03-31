package Task7;

class VipRoom extends Room {
    public VipRoom() {
        super(2000000);
    }

    @Override
    public double totalPrice(int nights) {
        return nights * price;
    }
}