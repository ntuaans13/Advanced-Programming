package Task.model;

import java.util.List;
import java.util.ArrayList;

public class Warehouse<T extends Product> {
    private List<T> items = new ArrayList<>();

    public void addProduct(T item) {
        items.add(item);
    }

    public void removeProduct(String id) {
        items.removeIf(item -> item.id.equals(id));
    }

    public void inventory() {
        for (T item : items) {
            System.out.println(item);
        }
    }
}
