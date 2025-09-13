import java.io.*;
import java.util.*;

public class StudentManagement {
    private static final String FILE_NAME = "students.dat";
    private static List<Student> studentList = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n====== MENU ======");
            System.out.println("1. Add new student");
            System.out.println("2. Save");
            System.out.println("3. Display all students");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: addStudent(sc); break;
                case 2: saveStudents(); break;
                case 3: displayStudents(); break;
                case 4:
                    System.out.println("Exiting program...");
                    sc.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void addStudent(Scanner sc) {
        System.out.print("Enter EnrolID: ");
        String enrolID = sc.nextLine();

        System.out.print("Enter First Name: ");
        String firstName = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        Student s = new Student(enrolID, firstName, lastName, age);
        studentList.add(s);
        System.out.println("✔ Student added successfully!");
    }

    private static void saveStudents() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(studentList);
            System.out.println("✔ Students saved to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
        }
    }

    private static void displayStudents() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            List<Student> students = (List<Student>) ois.readObject();

            System.out.println("\n===== STUDENT LIST =====");
            System.out.printf("%-10s %-15s %-15s %-5s\n", "EnrolID", "FirstName", "LastName", "Age");
            System.out.println("-----------------------------------------------");
            for (Student s : students) {
                System.out.printf("%-10s %-15s %-15s %-5d\n",
                        s.getEnrolID(), s.getFirstName(), s.getLastName(), s.getAge());
            }
        } catch (FileNotFoundException e) {
            System.out.println("❌ No data file found. Please save students first.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
