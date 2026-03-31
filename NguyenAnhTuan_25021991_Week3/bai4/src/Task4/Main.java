package Task4;

public class Main {
    public static void main(String[] args) {
        Animal a = new Dog();
        Cat c;
        // c = (Cat) a;
        // c.makeSound();
        if (a instanceof Cat) {
            c = (Cat) a;
            c.makeSound();
        } else
            System.out.println("Day khong phai la meo");

    }
}