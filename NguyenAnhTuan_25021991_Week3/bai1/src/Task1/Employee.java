package Task1;

public class Employee extends Person {
    protected double salary;

    // public Employee() {
    // System.out.println("2. Employee is created");
    // }

    public Employee(String name) {
        super(name);
        System.out.println("2. Employee is created");
    }
}
