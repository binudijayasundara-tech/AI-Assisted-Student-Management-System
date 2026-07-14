import java.util.*;
// AI-Assisted Student Management System 
// checking validation
public class Main_AI {
    static class Student {
        int id, age;
        String name, course;
        double marks;
        Student(int id, String name, int age, String course, double marks) {
            this.id = id; this.name = name; this.age = age;
            this.course = course; this.marks = marks;
        }
        public String toString() {
            return id + "\t" + name + "\t" + age + "\t" + course + "\t" + marks;
        }
    }
    static List<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n1.Add 2.View 3.Search 4.Update 5.Delete 6.Exit");
            System.out.print("Choice: ");
            choice = getInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> System.out.println("Bye!");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 6);
    }
    // AI-suggested helper: keeps asking until a valid integer is entered
    static int getInt() {
        while (!sc.hasNextInt()) { sc.next(); System.out.print("Enter a number: "); }
        int val = sc.nextInt(); sc.nextLine();
        return val;
    }
    static void addStudent() {
        System.out.print("ID: "); int id = getInt();
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Age: "); int age = getInt();
        System.out.print("Course: "); String course = sc.nextLine();
        System.out.print("Marks: "); double marks = sc.nextDouble(); sc.nextLine();
        students.add(new Student(id, name, age, course, marks));
        System.out.println("Added successfully.");
    }
    static void viewStudents() {
        if (students.isEmpty()) { System.out.println("No records."); return; }
        System.out.println("ID\tName\tAge\tCourse\tMarks");
        for (Student s : students) System.out.println(s);
    }
    static void searchStudent() {
        System.out.print("ID to search: "); int id = getInt();
        for (Student s : students) if (s.id == id) { System.out.println(s); return; }
        System.out.println("Not found.");
    }
    static void updateStudent() {
        System.out.print("ID to update: "); int id = getInt();
        for (Student s : students) {
            if (s.id == id) {
                System.out.print("New Name: "); s.name = sc.nextLine();
                System.out.print("New Age: "); s.age = getInt();
                System.out.print("New Course: "); s.course = sc.nextLine();
                System.out.print("New Marks: "); s.marks = sc.nextDouble(); sc.nextLine();
                System.out.println("Updated.");
                return;
            }
        }
        System.out.println("Not found.");
    }
    static void deleteStudent() {
        System.out.print("ID to delete: "); int id = getInt();
        students.removeIf(s -> s.id == id);
        System.out.println("Deleted (if existed).");
    }
}
