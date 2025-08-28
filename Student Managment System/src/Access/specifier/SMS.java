package Access.specifier;

public class SMS {
    public static void main(String[] args) {
        Student s1 = new Student("Alice", 1, 92, "CSE");
        StudentHelper helper = new StudentHelper();

        // Access specifiers in action:
        System.out.println("--- Access Specifiers Demo ---");

        // Public variable
        System.out.println("Name (public): " + s1.name);

        // Protected variable (accessible in same package)
        System.out.println("Roll No (protected): " + s1.rollNo);

        // Default variable (same package access)
        System.out.println("Dept (default): " + s1.department);

        // ❌ Private variable - not accessible directly
        // System.out.println(s1.marks);  // ERROR

        // Instead, use public method to access private data
        s1.displayStudentInfo();
        s1.showGrade();
        helper.printCollege();
    }
}
/*Access Specifiers in Java

There are 4 access levels in Java:

Modifier	Class	Package	Subclass	World
public		✅			✅		✅		✅
protected	✅			✅		✅		❌
(default)*	✅			✅		❌		❌
private		✅			❌		❌		❌*/