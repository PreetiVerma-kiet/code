package Access.specifier;

//Public class: can be accessed from anywhere
public class Student {
 // ---------------- Variables ----------------
 public String name;            // accessible anywhere
 protected int rollNo;          // accessible in same package + subclasses
 String department;             // default (package-private), only within same package
 private int marks;             // accessible only inside Student class

 // ---------------- Static & Final ----------------
 public static String collegeName = "NIT Delhi";
 public static final String UNIVERSITY_NAME = "AKTU";

 // ---------------- Constructor ----------------
 public Student(String name, int rollNo, int marks, String dept) {
     this.name = name;
     this.rollNo = rollNo;
     this.marks = marks;
     this.department = dept;
 }

 // ---------------- Methods ----------------
 // Public method: can be used anywhere
 public void displayStudentInfo() {
     System.out.println("Name: " + name);
     System.out.println("Roll No: " + rollNo);
     System.out.println("Dept: " + department);
     System.out.println("College: " + collegeName);
     System.out.println("University: " + UNIVERSITY_NAME);

     // accessing private variable inside class ✅
     System.out.println("Marks (private): " + marks);
 }

 // Private method: only accessible inside class
 private void calculateGrade() {
     if (marks >= 90) {
         System.out.println("Grade: A");
     } else if (marks >= 75) {
         System.out.println("Grade: B");
     } else {
         System.out.println("Grade: C");
     }
 }

 // Public wrapper to access private method
 public void showGrade() {
     calculateGrade(); // private method called inside public method
 }
}
