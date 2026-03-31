package Task.model;

import java.util.*;

public class LibraryManager {

    private List<Book> listStorage = new ArrayList<>();
    private Map<String, Book> hashMapStorage = new HashMap<>();
    private Map<String, Book> treeMapStorage = new TreeMap<>();

    public void addToArrayList(Book book) {
        listStorage.add(book);
    }

    public Book findInArrayList(String id) {
        for (Book b : listStorage) {
            if (b.getId().equals(id)) return b;
        }
        return null;
    }

    public void removeFromArrayList(String id) {
        listStorage.removeIf(b -> b.getId().equals(id));
    }

    public void addToHashMap(Book book) {
        hashMapStorage.put(book.getId(), book);
    }

    public Book findInHashMap(String id) {
        return hashMapStorage.get(id);
    }

    public void removeFromHashMap(String id) {
        hashMapStorage.remove(id);
    }

    public void addToTreeMap(Book book) {
        treeMapStorage.put(book.getId(), book);
    }

    public Book findInTreeMap(String id) {
        return treeMapStorage.get(id);
    }

    public void removeFromTreeMap(String id) {
        treeMapStorage.remove(id);
    }
    public void printAll(String type) {
        System.out.println("\n--- Library Content (" + type + ") ---");
        Collection<Book> books = null;
        if (type.equals("ArrayList")) books = listStorage;
        else if (type.equals("HashMap")) books = hashMapStorage.values();
        else if (type.equals("TreeMap")) books = treeMapStorage.values();

        if (books != null) {
            books.forEach(System.out::println);
        }
    }
}
