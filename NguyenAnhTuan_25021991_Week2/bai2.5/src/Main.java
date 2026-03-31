public class Main {
    public static void main(String[] args) {
        Book a = new Book("abc", "agatha", 3.6);
        Book b = new Book("abc", "agatha", 3.6);
        System.out.println((a == b) + " " + (a.equals(b)));
    }
}