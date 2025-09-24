// Abstract Class (Demonstrates Abstraction)
abstract class Student {
    // Attributes
    String name;
    int id;

    // Constructor
    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Abstract Method
    public abstract void study();

    // Concrete Method
    public void displayInfo() {
        System.out.println("Student Name: " + name + ", ID: " + id);
    }
}

// Subclass 1
class Postgraduate extends Student {
    String researchArea;

    public Postgraduate(String name, int id, String researchArea) {
        super(name, id);
        this.researchArea = researchArea;
    }

    public void study() {
        System.out.println(name + " (Postgraduate) is conducting research in " + researchArea + ".");
    }

    public void defendProposal() {
        System.out.println(name + " has defended a proposal on: " + researchArea);
    }
}

// Subclass 2
class Graduate extends Student {
    String thesisTopic;

    public Graduate(String name, int id, String thesisTopic) {
        super(name, id);
        this.thesisTopic = thesisTopic;
    }

    public void study() {
        System.out.println(name + " (Graduate) is writing a thesis on: " + thesisTopic);
    }

    public void submitThesis() {
        System.out.println(name + " has submitted a thesis on: " + thesisTopic);
    }
}

// Independent Class
class Lecturer {
    String lecturerName;
    String department;

    public Lecturer(String lecturerName, String department) {
        this.lecturerName = lecturerName;
        this.department = department;
    }

    public void teachCourse(String course) {
        System.out.println("Lecturer " + lecturerName + " from " + department + " department is teaching " + course + ".");
    }

    public void supervise(Student s) {
        System.out.println("Lecturer " + lecturerName + " is supervising student: " + s.name);
    }
}

// Main Class
public class OOPTest {
    public static void main(String[] args) {
        // Create multiple students
        Postgraduate pg1 = new Postgraduate("Belvin Wafula", 100, "Disease detection");
        Postgraduate pg2 = new Postgraduate("Sharon Ajaa", 150, "Mental health");
        Graduate grad1 = new Graduate("Eldon Tumushabe", 201, "Machine Learning");
        Graduate grad2 = new Graduate("Phillip Wakari", 202, "Smart cities");

        // Put them into an array
        Student[] students = {pg1, pg2, grad1, grad2};

        // Create Lecturer
        Lecturer lec1 = new Lecturer("Prof. Brian Kasozi", "Information Technology");
        lec1.teachCourse("Machine Learning");

        System.out.println("\n--- Students Information & Activities ---");
        for (Student s : students) {
            s.displayInfo();
            s.study(); // Each behaves differently (polymorphism)
        }

        System.out.println("\n--- Lecturer Supervision ---");
        for (Student s : students) {
            lec1.supervise(s);
        }

        // Call specific methods
        pg1.defendProposal();
        pg2.defendProposal();
        grad1.submitThesis();
        grad2.submitThesis();
    }
}

