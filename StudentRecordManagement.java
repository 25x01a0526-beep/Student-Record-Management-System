import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
public class StudentRecordManagement {
    static class Student {
        String id;
        String name;
        String department;
        int year;
        double marks;
        Student(String id, String name, String department,
                int year, double marks) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.year = year;
            this.marks = marks;
        }
        void display() {
            System.out.println("ID: " + id
                + " | Name: " + name
                + " | Department: " + department
                + " | Year: " + year
                + " | Marks: " + marks);
        }
    }
    static ArrayList<Student> students = new ArrayList<>();
    static HashMap<String, Student> studentMap = new HashMap<>();
    static HashSet<String> studentIds = new HashSet<>();
    static Scanner sc = new Scanner(System.in);
    static void addStudent() {
        System.out.println("\\n--- ADD STUDENT ---");
        System.out.print("Enter student ID: ");
        String id = sc.nextLine().trim();
        if (id.isEmpty() || studentIds.contains(id)) {
            System.out.println("Invalid or duplicate student ID.");
            return;
        }
        System.out.print("Enter name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter department: ");
        String department = sc.nextLine().trim();
        try {
            System.out.print("Enter year: ");
            int year = Integer.parseInt(sc.nextLine());
            System.out.print("Enter marks: ");
            double marks = Double.parseDouble(sc.nextLine());
            if (name.isEmpty() || department.isEmpty()
                    || year < 1 || year > 6
                    || marks < 0 || marks > 100) {
                System.out.println("Please enter valid student details.");
                return;
            }
            Student s = new Student(id, name, department, year, marks);
            students.add(s);
            studentMap.put(id, s);
            studentIds.add(id);
            System.out.println("Student record added successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Year and marks must be numeric.");
        }
    }
    static void displayStudents() {
        System.out.println("\\n--- STUDENT RECORDS ---");
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        for (Student s : students) {
            s.display();
        }
    }
    static void searchStudent() {
        System.out.print("Enter student ID to search: ");
        String id = sc.nextLine().trim();
        Student s = studentMap.get(id);
        if (s == null) {
            System.out.println("Student record not found.");
        } else {
            s.display();
        }
    }
    static void updateStudent() {
        System.out.print("Enter student ID to update: ");
        String id = sc.nextLine().trim();
        Student s = studentMap.get(id);
        if (s == null) {
            System.out.println("Student record not found.");
            return;
        }
        System.out.print("Enter new name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter new department: ");
        String department = sc.nextLine().trim();
        try {
            System.out.print("Enter new year: ");
            int year = Integer.parseInt(sc.nextLine());
            System.out.print("Enter new marks: ");
            double marks = Double.parseDouble(sc.nextLine());
            if (name.isEmpty() || department.isEmpty()
                    || year < 1 || year > 6
                    || marks < 0 || marks > 100) {
                System.out.println("Invalid details. Update cancelled.");
                return;
            }
            s.name = name;
            s.department = department;
            s.year = year;
            s.marks = marks;
            System.out.println("Student record updated successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input. Update cancelled.");
        }
    }
    static void deleteStudent() {
        System.out.print("Enter student ID to delete: ");
        String id = sc.nextLine().trim();
        Student s = studentMap.remove(id);
        if (s == null) {
            System.out.println("Student record not found.");
            return;
        }
        students.remove(s);
        studentIds.remove(id);
        System.out.println("Student record deleted successfully.");
    }
    static void sortStudentsByName() {
        Collections.sort(students,
            Comparator.comparing(s -> s.name.toLowerCase()));
        System.out.println("Records sorted by student name.");
        displayStudents();
    }
    public static void main(String[] args) {
        int choice = 0;
        do {
            System.out.println("\\n=== STUDENT RECORD MANAGEMENT ===");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort Students by Name");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                choice = 0;
            }
            switch (choice) {
                case 1: addStudent(); break;
                case 2: displayStudents(); break;
                case 3: searchStudent(); break;
                case 4: updateStudent(); break;
                case 5: deleteStudent(); break;
                case 6: sortStudentsByName(); break;
                case 7:
                    System.out.println("Thank you for using the system.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 7);
        sc.close();
    }
}
