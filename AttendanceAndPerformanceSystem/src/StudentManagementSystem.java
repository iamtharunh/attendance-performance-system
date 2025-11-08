import java.util.Scanner;

public class StudentManagementSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentDAO studentDAO = new StudentDAO();

        System.out.println("Welcome to the Student Management System");

        System.out.println("Please enter the student's details:");

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter student email: ");
        String email = scanner.nextLine();

        Student newStudent = new Student(0, name, email);

        studentDAO.addStudent(newStudent);

        System.out.println("Student added successfully!");

        System.out.println("Current list of students:");
        studentDAO.getAllStudents();

        scanner.close();
    }
}
