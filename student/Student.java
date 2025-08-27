package student;

public class Student {
    public int rollNumber;
    private String name;
    protected String department;
    char section;
    int noOfHours;
    static String collegeName = "KIET"; // class variable

    // Parameterized constructor
    public Student(int rollNumber, String name, String department, char section) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.department = department;
        this.section = section;
    }

    // Default constructor
    public Student() {
        this.rollNumber = 3;
        this.name = "Unknown";
        this.department = "AI";
        this.section = 'C';
    }

    // Methods
    public void studying(int noOfHours) {
        System.out.println("The student is studying for " + noOfHours + " hours.");
    }

    public void playing() {
        System.out.println("Student is playing.");
    }

    public void displayInfo() {
        System.out.println("The name of the student is " + name + " | College: " + collegeName);
    }

    // Main method
    public static void main(String[] args) {
        Student student1 = new Student(153, "Mohammad Fahim", "AI", 'C'); // parameterized constructor
        Student student2 = new Student(); // default constructor

        student1.displayInfo();
        student1.studying(5);
        student2.displayInfo();
    }
}