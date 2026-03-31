package Task7;

class StandardRoom extends Room {
    public StandardRoom() {
        super(500000);
    }

    @Override
    public double totalPrice(int nights) {
        double total = nights * price;
        if (nights > 3) {
            total *= 0.95;
        }
        return total;
    }
}