public class Inventory {
    private Product[] items;

    public Inventory(Product[] items) {
        this.items = items;
    }

    public void showItems() {
        for (Product item : items) {
            item.display();
        }
    }
}