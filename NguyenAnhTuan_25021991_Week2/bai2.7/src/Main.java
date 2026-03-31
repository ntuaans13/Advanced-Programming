public class Main {
    public static void main(String[] args) {
        Product[] arr = {
                new Product("01", "alice", 3.6),
                new Product("02", "bob", 6.3)
        };
        Inventory kho = new Inventory(arr);
        arr[0].setPrice(4.5);
        kho.showItems();
    }
}
