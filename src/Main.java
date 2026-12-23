import java.util.List;
import java.util.Scanner;

/**
 * Provides the console interface for the registration system.
 */
public final class Main {

    /** Reads user input from the console. */
    private static final Scanner SCANNER = new Scanner(System.in);

    /**
     * Prevents instances of this utility class.
     */
    private Main() {
        // Utility class; not intended to be instantiated.
    }

    /**
     * Starts the Student Course Registration System.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(final String[] args) {
        final StudentManager studentManager = new StudentManager();
        final CourseManager courseManager = new CourseManager();

        final RegistrationManager registrationManager =
                new RegistrationManager(studentManager, courseManager);

        boolean running = true;

        while (running) {
            System.out.println("\n==================================");
            System.out.println(" Student Course Registration System");
            System.out.println("==================================");
            System.out.println("1. Add a Student");
            System.out.println("2. Add a Course");
            System.out.println("3. Display Available Courses");
            System.out.println("4. Register a Student in a Course");
            System.out.println("5. Display a Student's Registered Courses");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            final String choice = SCANNER.nextLine().trim();

            switch (choice) {
                case "1":
                    addStudent(studentManager);
                    break;
                case "2":
                    addCourse(courseManager);
                    break;
                case "3":
                    displayAvailableCourses(courseManager);
                    break;
                case "4":
                    registerStudent(registrationManager);
                    break;
                case "5":
                    displayRegisteredCourses(
                            registrationManager, studentManager);
                    break;
                case "0":
                    running = false;
                    System.out.println(
                            "Thank you for using the system!");
                    break;
                default:
                    System.out.println(
                            "Invalid choice. Please try again.");
            }
        }

        SCANNER.close();
    }

    /**
     * Reads student details and attempts to add the student.
     *
     * @param manager the student manager
     */
    private static void addStudent(final StudentManager manager) {
        System.out.print("Enter Student ID: ");
        final String studentId = SCANNER.nextLine().trim();

        System.out.print("Enter Student Name: ");
        final String name = SCANNER.nextLine().trim();

        final Student student = new Student(studentId, name);

        if (manager.addStudent(student)) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println(
                    "Failed to add student. Check the information or ID.");
        }
    }

    /**
     * Reads course details and attempts to add the course.
     *
     * @param manager the course manager
     */
    private static void addCourse(final CourseManager manager) {
        System.out.print("Enter Course ID: ");
        final String courseId = SCANNER.nextLine().trim();

        System.out.print("Enter Course Name: ");
        final String courseName = SCANNER.nextLine().trim();

        final Course course = new Course(courseId, courseName);

        if (manager.addCourse(course)) {
            System.out.println("Course added successfully!");
        } else {
            System.out.println(
                    "Failed to add course. Check the information or ID.");
        }
    }

    /**
     * Displays all courses that are currently available.
     *
     * @param manager the course manager
     */
    private static void displayAvailableCourses(
            final CourseManager manager) {
        final List<Course> courses = manager.getAvailableCourses();

        if (courses.isEmpty()) {
            System.out.println("No available courses found.");
            return;
        }

        System.out.println("\nAvailable Courses:");

        for (final Course course : courses) {
            System.out.println(course);
        }
    }

    /**
     * Reads student and course IDs and attempts a registration.
     *
     * @param manager the registration manager
     */
    private static void registerStudent(
            final RegistrationManager manager) {
        System.out.print("Enter Student ID: ");
        final String studentId = SCANNER.nextLine().trim();

        System.out.print("Enter Course ID: ");
        final String courseId = SCANNER.nextLine().trim();

        if (manager.registerStudent(studentId, courseId)) {
            System.out.println(
                    "Registration completed successfully!");
        } else {
            System.out.println(
                    "Registration failed. Student or course may not exist, "
                    + "or the student is already registered.");
        }
    }

    /**
     * Displays the courses registered by a selected student.
     *
     * @param registrationManager manager used to retrieve registrations
     * @param studentManager manager used to verify the student
     */
    private static void displayRegisteredCourses(
            final RegistrationManager registrationManager,
            final StudentManager studentManager) {
        System.out.print("Enter Student ID: ");
        final String studentId = SCANNER.nextLine().trim();

        if (studentManager.findStudentById(studentId) == null) {
            System.out.println("Student not found.");
            return;
        }

        final List<Course> courses =
                registrationManager.getRegisteredCourses(studentId);

        if (courses.isEmpty()) {
            System.out.println(
                    "This student has no registered courses.");
            return;
        }

        System.out.println("\nRegistered Courses:");

        for (final Course course : courses) {
            System.out.println(course);
        }
    }
}
