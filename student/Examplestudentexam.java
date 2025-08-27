package exam;

import student.*; // importing all classes from student package

public class Examplestudentexam extends Student {
    public static void main(String[] args) {
        Student s1 = new Student(1, "Fahim", "AI", 'C');
        
        Examplestudentexam obj = new Examplestudentexam();
        obj.department = "AI";  // fixed case (was Department)
        
        // optional: test methods
        s1.displayInfo();
        obj.displayInfo();
    }
}
