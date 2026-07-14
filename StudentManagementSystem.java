import java.util.ArrayList;
import java.util.Scanner;
// Updated validation
public class StudentManagementSystem {
    static class Student {
        int id;
        String name;
        int age;
        String course;
        double marks;
 
        Student(int id, String name, int age, String course, double marks) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.course = course;
            this.marks = marks;
        }
 
        void print() {
            System.out.println(id + "\t" + name + "\t" + age + "\t" + course + "\t" + marks);
        }
    }
    static ArrayList<Student> students = new ArrayList<Student>();
    static Scanner sc = new Scanner(System.in);
 
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Student Management System (Traditional) =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine());
 
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }
    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Course: ");
        String course = sc.nextLine();
        System.out.print("Enter Marks: ");
        double marks = Double.parseDouble(sc.nextLine());
        students.add(new Student(id, name, age, course, marks));
        System.out.println("Student added successfully.");
    }
    static void viewStudents() {
        if (students.size() == 0) {
            System.out.println("No records found.");
            return;
        }
        System.out.println("ID\tName\tAge\tCourse\tMarks");
        for (int i = 0; i < students.size(); i++) {
            students.get(i).print();
        }
    }
 
    static void searchStudent() {
        System.out.print("Enter ID to search: ");
        int id = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).id == id) {
                students.get(i).print();
                return;
            }
        }
        System.out.println("Student not found.");
    }
 
    static void updateStudent() {
        System.out.print("Enter ID to update: ");
        int id = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).id == id) {
                System.out.print("Enter new Name: ");
                students.get(i).name = sc.nextLine();
                System.out.print("Enter new Age: ");
                students.get(i).age = Integer.parseInt(sc.nextLine());
                System.out.print("Enter new Course: ");
                students.get(i).course = sc.nextLine();
                System.out.print("Enter new Marks: ");
                students.get(i).marks = Double.parseDouble(sc.nextLine());
                System.out.println("Student updated.");
                return;
            }
        }
        System.out.println("Student not found.");
    }
    static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).id == id) {
                students.remove(i);
                System.out.println("Student deleted.");
                return;
            }
        }
        System.out.println("Student not found.");
    }
}
