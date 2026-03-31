package Task;

import Task.model.*;

public class Main {
    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();
        Book b1 = new Book("B003", "Java Core", "John Smith", 2020);
        Book b2 = new Book("B001", "Python Basics", "Alice Lee", 2019);
        Book b3 = new Book("B005", "Data Structures", "Bob Wang", 2021);
        Book b4 = new Book("B002", "Algorithm Design", "Clara J.", 2022);
        Book b5 = new Book("B004", "Web Dev 101", "David K.", 2018);

        manager.addToArrayList(b1);
        manager.addToArrayList(b2);
        manager.addToArrayList(b3);
        manager.addToArrayList(b4);
        manager.addToArrayList(b5);

        manager.addToHashMap(b1);
        manager.addToHashMap(b2);
        manager.addToHashMap(b3);
        manager.addToHashMap(b4);
        manager.addToHashMap(b5);

        manager.addToTreeMap(b1);
        manager.addToTreeMap(b2);
        manager.addToTreeMap(b3);
        manager.addToTreeMap(b4);
        manager.addToTreeMap(b5);

        manager.printAll("ArrayList");
        manager.printAll("TreeMap");

        System.out.println("\nSearching for ID B002 in HashMap: " + manager.findInHashMap("B002"));

        manager.removeFromArrayList("B001");
        manager.removeFromHashMap("B001");
        manager.removeFromTreeMap("B001");

        System.out.println("\n--- After Deleting B001 ---");
        manager.printAll("HashMap");
    }
}