public class Employee {
    private String name;
    private MyDate birthday;

    public Employee(String name, MyDate birthday) {
        this.name = name;
        this.birthday = birthday;
    }

    public Employee(Employee other) {
        this.name = other.name;
        this.birthday = new MyDate(other.birthday);
    }

    public void setBirthday(MyDate birthday) {
        this.birthday = new MyDate(birthday);
    }

    public void displayBirthday() {
        System.out.println(birthday.getDay() + "/" + birthday.getMonth() + "/" + birthday.getYear());
    }
}