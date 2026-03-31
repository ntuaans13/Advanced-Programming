public class Student {
    private String id;
    private String name;
    private String email;
    private double gpa;

    public Student() {
        this.id = "N/A";
        this.name = "Unknown";
        this.email = "N/A";
        this.gpa = 0.0;
    }

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.email = "N/A";
        this.gpa = 0.0;
    }

    public Student(String id, String name, String email, double gpa) {
        this.id = id;
        this.name = name;
        this.email = email;
        setGpa(gpa);
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            System.err.println("Invalid GPA");
        }
    }

    public double getGpa() {
        return gpa;
    }

    public void displayInfo() {
        System.out.println("[ID: " + id + ", Name: " + name + ", Email: " + email + ", GPA: " + gpa + "]");
    }

    public static void main(String[] args) {
        Student a = new Student();
        Student b = new Student("6h50", "Messi");
        Student c = new Student("2007", "Tuan", "hihi@gmail.com", 4.0);
        a.displayInfo();
        b.displayInfo();
        c.displayInfo();
        a.setGpa(-0.5);
    }
}