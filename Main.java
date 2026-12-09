import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Person> people = new ArrayList<>();
        ArrayList<Course> courses = new ArrayList<>();

        // Sample initial data using superclass reference (Runtime Polymorphism)
        people.add(new Student("Ali Ahmad", "ali@student.edu.my", "S1001", "BIT", 3.75));
        courses.add(new Course("BIT1123", "Object Oriented Programming", 3));

        boolean running = true;

        while (running) {
            System.out.println("\n=== STUDENT MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Members");
            System.out.println("3. Update Student CGPA");
            System.out.println("4. Add Course & View Courses");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // consume newline
            } else {
                System.out.println("Please enter a valid number.");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Enter Student ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Enter Programme: ");
                    String prog = scanner.nextLine();
                    System.out.print("Enter CGPA (0.0 - 4.0): ");
                    double cgpa = scanner.nextDouble();
                    scanner.nextLine();

                    Person newStudent = new Student(name, email, id, prog, cgpa);
                    people.add(newStudent);
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    System.out.println("\n--- Member List ---");
                    if (people.isEmpty()) {
                        System.out.println("No records found.");
                    } else {
                        for (Person p : people) {
                            p.displayInfo(); // Runtime polymorphism
                            System.out.println("---------------------------");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to update CGPA: ");
                    String targetId = scanner.nextLine();
                    boolean found = false;

                    for (Person p : people) {
                        if (p instanceof Student) {
                            Student s = (Student) p;
                            if (s.getStudentId().equalsIgnoreCase(targetId)) {
                                System.out.print("Enter new CGPA: ");
                                double newCgpa = scanner.nextDouble();
                                scanner.nextLine();
                                s.setCgpa(newCgpa);
                                System.out.println("CGPA updated!");
                                found = true;
                                break;
                            }
                        }
                    }

                    if (!found) {
                        System.out.println("Student ID not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Course Code: ");
                    String code = scanner.nextLine();
                    System.out.print("Enter Course Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Credit Hours: ");
                    int credits = scanner.nextInt();
                    scanner.nextLine();

                    courses.add(new Course(code, title, credits));
                    System.out.println("\n--- Available Courses ---");
                    for (Course c : courses) {
                        c.displayCourse();
                    }
                    break;

                case 5:
                    running = false;
                    System.out.println("Exiting system. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Try 1 to 5.");
            }
        }

        scanner.close();
    }
}
