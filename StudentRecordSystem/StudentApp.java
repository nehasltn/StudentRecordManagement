import model.Student;
import service.StudentService;

import java.util.Scanner;

public class StudentApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();

    public static void main(String[] args) {
        System.out.println("Welcome to Student Record Management System");

        while (true) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> studentService.displayAllStudents();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> {
                    System.out.println("Thank you for using the system. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n========= MENU =========");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Exit");
        System.out.println("========================");
    }

    private static void addStudent() {
        int id = readInt("Enter Student ID: ");
        String name = readLine("Enter Student Name: ");
        double marks = readDouble("Enter Student Marks: ");
        Student student = new Student(id, name, marks);
        studentService.addStudent(student);
    }

    private static void updateStudent() {
        int id = readInt("Enter Student ID to update: ");
        String name = readLine("Enter new name: ");
        double marks = readDouble("Enter new marks: ");
        studentService.updateStudent(id, name, marks);
    }

    private static void deleteStudent() {
        int id = readInt("Enter Student ID to delete: ");
        studentService.deleteStudent(id);
    }

    // Input helper methods
    private static int readInt(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine());
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(scanner.nextLine());
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}