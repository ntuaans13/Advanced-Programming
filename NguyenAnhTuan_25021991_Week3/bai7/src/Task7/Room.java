package Task7;

abstract class Room {
    protected double price;

    public Room(double price) {
        this.price = price;
    }

    public abstract double totalPrice(int nights);
}