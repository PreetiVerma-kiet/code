package Final.Static.varaible.method;

class Student {
    // static variable: shared by all students
    static String collegeName = "NIT Delhi";  
    static int studentCount = 0;

    // final variable: constant values (cannot change)
    public static final String UNIVERSITY_NAME = "AKTU";  
    public static final int MAX_MARKS = 100;

    // instance variables
    private String name;
    private int rollNo;
    private int marks;

    // constructor
    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
        studentCount++;              // update count whenever new student is created
        this.rollNo = studentCount;  // rollNo is auto-generated based on count
    }

    // final method: cannot be overridden (ID card format must stay same)
    public final void generateIDCard() {
        System.out.println("=== Student ID Card ===");
        System.out.println("Name      : " + name);
        System.out.println("Roll No   : " + rollNo);
        System.out.println("College   : " + collegeName);
        System.out.println("University: " + UNIVERSITY_NAME);
        System.out.println("========================");
    }

    // instance method
    public void displayDetails() {
        System.out.println(name + " scored " + marks + "/" + MAX_MARKS);
    }

    // static method (utility method for SMS)
    public static void showTotalStudents() {
        System.out.println("Total registered students: " + studentCount);
    }
}

public class StudentManagmentSystem {
    public static void main(String[] args) {
        // Adding students
        Student s1 = new Student("Alice", 85);
        Student s2 = new Student("Bob", 92);
        Access.specifier.Student s3= new Access.specifier.Student("Charlie", 78, 101, "CSE"); // Using Access.specifier.Student for demonstration
        //StudentHelper helper = new StudentHelper();

        // Display details
        s1.displayDetails();
        s2.displayDetails();

        // Change static variable (college name changes for ALL students)
        Student.collegeName = "IIT Delhi";

        // Generate ID Cards (final method)
        s1.generateIDCard();
        s2.generateIDCard();
        
        s3.name="Preeti";
        s3.marks=3;

        // Static method call (without object)
        Student.showTotalStudents();
    }
}
