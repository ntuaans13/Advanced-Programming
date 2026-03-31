package Task.model;

import java.util.List;
import java.util.ArrayList;

public class LibrarySection<T extends MediaItem> {
    private List<T> items = new ArrayList<>();

    public void addItem(T item) {
        items.add(item);
    }

    public void removeItem(String id) {
        items.removeIf(item -> item.id.equals(id));
    }

    public void displayItems() {
        for (T item : items) {
            System.out.println(item);
        }
    }
}