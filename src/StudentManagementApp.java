import java.util.ArrayList;
import java.util.Scanner;

// Student class
class Student {
    private int id;
    private String name;
    private double grade;

    // Constructor ==> Initializes new student objects when created.
    public Student(int id, String name, double grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    // Getters ==> for access data
    public int getId() { return id; }
    public String getName() { return name; }
    public double getGrade() { return grade; }

    // Setters ==> for set data
    public void setName(String name) { this.name = name; }
    public void setGrade(double grade) { this.grade = grade; }

    // toString for display
    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Grade: %.2f", id, name, grade);
    }
}


class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    // Adds a new student object to the list.
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("✅ Student added successfully.");
    }

    // Remove student by ID
    public void removeStudent(int id) {
        boolean removed = students.removeIf(s -> s.getId() == id);
        if (removed) {
            System.out.println("🗑️ Student removed successfully.");
        } else {
            System.out.println("⚠️ Student with ID " + id + " not found.");
        }
    }

    // Display all students
    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
        } else {
            System.out.println("\n--- Student List ---");
            students.forEach(System.out::println);
        }
    }
}

// Main class
public class StudentManagementApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Display Students");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Grade: ");
                    double grade = sc.nextDouble();
                    manager.addStudent(new Student(id, name, grade));
                    break;
                case 2:
                    System.out.print("Enter ID to remove: ");
                    int removeId = sc.nextInt();
                    manager.removeStudent(removeId);
                    break;
                case 3:
                    manager.displayStudents();
                    break;
                case 0:
                    System.out.println("👋 Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}
