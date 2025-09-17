package Task1;

import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private int id;
    private String name;
    private double grade;

    // Constructor
    public Student(int id, String name, double grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getGrade() {
        return grade;
    }

    // toString() method for display
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Grade: " + grade;
    }
}

public class StudentManagementSystem {
    
    // ArrayList to store students
    private static ArrayList<Student> students = new ArrayList<>();

    // Method to add a new student
    public static void addStudent(int id, String name, double grade) {
        Student newStudent = new Student(id, name, grade);
        students.add(newStudent);
        System.out.println("Student added successfully!");
    }

    // Method to remove a student by ID
    public static void removeStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                students.remove(student);
                System.out.println("Student removed successfully!");
                return;
            }
        }
        System.out.println("Student with ID " + id + " not found.");
    }

    // Method to display all students
    public static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students to display.");
            return;
        }
        System.out.println("List of all students:");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        // Sample data
        addStudent(1, "John Doe", 85.5);
        addStudent(2, "Jane Smith", 92.0);
        addStudent(3, "Sam Brown", 78.3);

        // Menu-driven loop for user input
        while (running) {
            System.out.println("\nStudent Management System");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Display Students");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            switch (choice) {
                case 1:
                    // Add student
                    int id;
                    while (true) {
                        System.out.print("Enter student ID: ");
                        id = scanner.nextInt();

                        // Check if this ID already exists
                        boolean exists = false;
                        for (Student student : students) {
                            if (student.getId() == id) {
                                exists = true;
                                break;
                            }
                        }
                        if (exists) {
                            System.out.println("This ID has already been registered. Please try another one.");
                        } else {
                            break;  // Exit the loop when a unique ID is provided
                        }
                    }

                    scanner.nextLine();  // Consume newline
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter student grade: ");
                    double grade = scanner.nextDouble();
                    addStudent(id, name, grade);
                    break;
                
                case 2:
                    // Remove student
                    System.out.print("Enter student ID to remove: ");
                    int removeId = scanner.nextInt();
                    removeStudent(removeId);
                    break;
                
                case 3:
                    // Display all students
                    displayStudents();
                    break;
                
                case 4:
                    // Exit
                    System.out.println("Exiting the system...");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }

        scanner.close();
    }
}
