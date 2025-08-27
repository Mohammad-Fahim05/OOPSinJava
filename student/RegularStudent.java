package student;

public class RegularStudent extends Student {
    int attendPer;
    String classRoom;

    // Constructor
    public RegularStudent(int rollNumber, String name, String department, char section, int attendPer, String classRoom) {
        super(rollNumber, name, department, section); // calling parent constructor
        this.attendPer = attendPer;
        this.classRoom = classRoom;
    }

    public void submitAssignment() {
        System.out.println("The student has submitted the assignment in hard copy.");
    }

    public void payFee() {
        System.out.println("The student in class room " + classRoom + " has submitted the platform fee.");
    }

    public void displayInfo() {
        System.out.println("Roll Number: " + rollNumber + ", Name: " + name + ", Department: " + department + ", Section: " + section + ", Attendance %: " + attendPer + ", Class Room: " + classRoom);
    }
}
