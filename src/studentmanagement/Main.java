
package studentmanagement;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Load student data
        loadStudents();

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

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
                    saveStudents();
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Add a new student
    static void addStudent() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        // Check duplicate ID
        for (Student s : students) {
            if (s.getId().equals(id)) {
                System.out.println("ID already exists!");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        students.add(new Student(id, name, age));
        System.out.println("Student added successfully!");
        saveStudents();
    }

    // View all students
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Search student by ID
    static void searchStudent() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        for (Student s : students) {
            if (s.getId().equals(id)) {
                System.out.println(s);
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Update student information
    static void updateStudent() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        for (Student s : students) {
            if (s.getId().equals(id)) {
                System.out.print("Enter new name: ");
                s.setName(sc.nextLine());

                System.out.print("Enter new age: ");
                s.setAge(sc.nextInt());
                sc.nextLine();

                System.out.println("Updated successfully!");
                saveStudents();
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Delete student by ID
    static void deleteStudent() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        for (Student s : students) {
            if (s.getId().equals(id)) {
                students.remove(s);
                System.out.println("Deleted successfully!");
                saveStudents();
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Save student data to file
    static void saveStudents() {
        try {
            FileWriter writer = new FileWriter("students.txt");

            for (Student s : students) {
                writer.write(s.getId() + ","
                        + s.getName() + "," 
                        + s.getAge() + "\n");
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving student data!");
        }
    }

    // Load student data from file
    static void loadStudents() {
        try {
            File file = new File("students.txt");

            if (file.exists()) {
                Scanner reader = new Scanner(file);

                while (reader.hasNextLine()) {
                    String line = reader.nextLine();
                    String[] data = line.split(",");

                    if (data.length == 3) {
                        String id = data[0];
                        String name = data[1];
                        int age = Integer.parseInt(data[2]);

                        students.add(new Student(id, name, age));
                    }
                }

                reader.close();
            }

        } catch (Exception e) {
            System.out.println("Error loading student data!");
        }
    }
}