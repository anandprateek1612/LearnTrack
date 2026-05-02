import entities.Student;
import exceptions.EntityNotFoundException;
import services.StudentService;
import services.CourseService;
import services.EnrollmentService;
import utilities.InputValidator;
import constants.MenuOptions;
import constants.AppConstants;

import java.util.Scanner;

public class Main {
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) throws EntityNotFoundException {
        InitializeSampleData();
        showMainMenu();
    }

    private static void showMainMenu() throws EntityNotFoundException {
        boolean running = true;
        while (running) {
            System.out.println(AppConstants.WELCOME_MESSAGE);
            System.out.println("\n╔════════════════════════════════════════════╗");
            System.out.println("║    LEARNTRACK - MANAGEMENT SYSTEM          ║");
            System.out.println("╠════════════════════════════════════════════╣");
            System.out.println("║  " + MenuOptions.STUDENT_MANAGEMENT + ". Student Management                     ║");
            System.out.println("║  " + MenuOptions.COURSE_MANAGEMENT + ". Course Management                      ║");
            System.out.println("║  " + MenuOptions.ENROLLMENT_MANAGEMENT + ". Enrollment Management                  ║");
            System.out.println("║  " + MenuOptions.EXIT + ". Exit                                   ║");
            System.out.println("╚════════════════════════════════════════════╝");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case MenuOptions.STUDENT_MANAGEMENT:
                    showStudentMenu();
                    break;
                case MenuOptions.COURSE_MANAGEMENT:
                    showCourseMenu();
                    break;
                case MenuOptions.ENROLLMENT_MANAGEMENT:
                    showEnrollmentMenu();
                    break;
                case MenuOptions.EXIT:
                    System.out.println(AppConstants.GOODBYE_MESSAGE);
                    running = false;
                    break;
                default:
                    System.out.println(AppConstants.INVALID_OPTION);
            }
        }
        scanner.close();
    }

    private static void showStudentMenu() {
        boolean inStudentMenu = true;
        while (inStudentMenu) {
            System.out.println("\n--- STUDENT MANAGEMENT ---");
            System.out.println(MenuOptions.ADD_STUDENT + ". Add new student");
            System.out.println(MenuOptions.VIEW_STUDENTS + ". View all students");
            System.out.println(MenuOptions.SEARCH_STUDENT + ". Search student by ID");
            System.out.println(MenuOptions.DEACTIVATE_STUDENT + ". Deactivate student");
            System.out.println(MenuOptions.BACK_TO_MAIN_MENU + ". Back to main menu");
            System.out.print("Choose option: ");

            String choice = InputValidator.getStringInput("Choose option: ");

            switch (choice) {
                case "1":
                    addNewStudent();
                    break;
                case "2":
                    studentService.listStudents();
                    break;
                case "3":
                    searchStudentById();
                    break;
                case "4":
                    deactivateStudent();
                    break;
                case "5":
                    inStudentMenu = false;
                    break;
                default:
                    System.out.println(AppConstants.INVALID_OPTION);
            }
        }
    }

    private static void addNewStudent() {
        try {
            System.out.print("Enter first name: ");
            String firstName = scanner.nextLine().trim();
            if (firstName.isEmpty()) throw new IllegalArgumentException("First name cannot be empty");

            System.out.print("Enter last name: ");
            String lastName = scanner.nextLine().trim();
            if (lastName.isEmpty()) throw new IllegalArgumentException("Last name cannot be empty");

            System.out.print("Enter email: ");
            String email = scanner.nextLine().trim();

            System.out.print("Enter batch: ");
            String batch = scanner.nextLine().trim();
            if (batch.isEmpty()) throw new IllegalArgumentException("Batch cannot be empty");

            if (email.isEmpty()) {
                studentService.addStudent(firstName, lastName, batch);
            } else {
                studentService.addStudent(firstName, lastName, email, batch);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchStudentById() {
        try {
            System.out.print("Enter student ID to search: ");
            int studentId = InputValidator.getIntInput("Enter student ID to search: ");
            Student student = studentService.getStudent(studentId);

            if (student != null) {
                System.out.println("\nFound: " + student);
            } else {
                System.out.println("Student with ID " + studentId + " not found");
            }
        } catch (IllegalArgumentException | EntityNotFoundException e) {
            System.out.println("Invalid ID format. Please enter a number.");
        }
    }

    private static void deactivateStudent() {
        try {
            System.out.print("Enter student ID to deactivate: ");
            int studentId = InputValidator.getIntInput("Enter student ID to deactivate: ");
            studentService.updateStudent(studentId, false);
        } catch (IllegalArgumentException | EntityNotFoundException e) {
            System.out.println("Invalid ID format.");
        }
    }

    private static void showCourseMenu() {
        boolean inCourseMenu = true;
        while (inCourseMenu) {
            System.out.println("\n--- COURSE MANAGEMENT ---");
            System.out.println(MenuOptions.ADD_COURSE + ". Add new course");
            System.out.println(MenuOptions.VIEW_COURSES + ". View all courses");
            System.out.println(MenuOptions.VIEW_ACTIVE_COURSES + ". View active courses");
            System.out.println(MenuOptions.TOGGLE_COURSE_STATUS + ". Activate/Deactivate course");
            System.out.println(MenuOptions.BACK_TO_MAIN_MENU + ". Back to main menu");
            System.out.print("Choose option: ");

            String choice = InputValidator.getStringInput("Choose option: ");

            switch (choice) {
                case "1":
                    addNewCourse();
                    break;
                case "2":
                    courseService.listCourses();
                    break;
                case "3":
                    courseService.listActiveCourses();
                    break;
                case "4":
                    toggleCourseStatus();
                    break;
                case "5":
                    inCourseMenu = false;
                    break;
                default:
                    System.out.println(AppConstants.INVALID_OPTION);
            }
        }
    }

    private static void addNewCourse() {
        try {
            System.out.print("Enter course name: ");
            String courseName = scanner.nextLine().trim();
            if (courseName.isEmpty()) throw new IllegalArgumentException("Course name cannot be empty");

            System.out.print("Enter description: ");
            String description = scanner.nextLine().trim();

            System.out.print("Enter duration (weeks): ");
            int duration = InputValidator.getIntInput("Enter duration (weeks): ");
            if (duration <= 0) throw new IllegalArgumentException("Duration must be positive");

            courseService.addCourse(courseName, description, duration);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void toggleCourseStatus() {
        try {
            System.out.print("Enter course ID: ");
            int courseId = InputValidator.getIntInput("Enter course ID: ");

            System.out.print("Set active? (true/false): ");
            boolean active = Boolean.parseBoolean(scanner.nextLine().trim());

            courseService.updateCourse(courseId, active);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input format.");
        }
    }


    private static void showEnrollmentMenu() throws EntityNotFoundException {
        boolean inEnrollmentMenu = true;
        while (inEnrollmentMenu) {
            System.out.println("\n--- ENROLLMENT MANAGEMENT ---");
            System.out.println("1. Enroll student in course");
            System.out.println("2. View all enrollments");
            System.out.println("3. View enrollments for a student");
            System.out.println("4. Update enrollment status");
            System.out.println("5. Back to main menu");
            System.out.print("Choose option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    enrollStudentInCourse();
                    break;
                case "2":
                    enrollmentService.listAllEnrollments();
                    break;
                case "3":
                    viewStudentEnrollments();
                    break;
                case "4":
                    updateEnrollmentStatus();
                    break;
                case "5":
                    inEnrollmentMenu = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void enrollStudentInCourse() {
        try {
            System.out.print("Enter student ID: ");
            int studentId = InputValidator.getIntInput("Enter student ID: ");

            System.out.print("Enter course ID: ");
            int courseId = InputValidator.getIntInput("Enter course ID: ");

            enrollmentService.enrollStudent(studentId, courseId);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid ID format. Please enter numbers.");
        } catch (EntityNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private static void viewStudentEnrollments() {
        try {
            System.out.print("Enter student ID: ");
            int studentId = InputValidator.getIntInput("Enter student ID: ");
            enrollmentService.listStudentEnrollments(studentId);
        } catch (IllegalArgumentException | EntityNotFoundException e) {
            System.out.println("Invalid ID format.");
        }
    }

    private static void updateEnrollmentStatus() {
        try {
            System.out.print("Enter enrollment ID: ");
            int enrollmentId = InputValidator.getIntInput("Enter enrollment ID: ");

            System.out.print("Enter new status (ACTIVE/COMPLETED/CANCELLED): ");
            String status = scanner.nextLine().trim().toUpperCase();

            enrollmentService.updateEnrollmentStatus(enrollmentId, status);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid ID format.");
        }
    }

    private static void InitializeSampleData() {
        studentService.addStudent("John", "Doe", "john@example.com", "Batch2024");
        studentService.addStudent("Jane", "Smith", "jane@example.com", "Batch2024");
        studentService.addStudent("Alice", "Johnson", "alice@example.com", "Batch2025");
        studentService.addStudent("Bob", "Williams", "bob@example.com", "Batch2023");

        // Add sample courses
        courseService.addCourse("Java Basics", "Learn Java fundamentals", 8);
        courseService.addCourse("Python Advanced", "Advanced Python programming", 10);
        courseService.addCourse("Web Development", "Full-stack web dev", 12);

        System.out.println("\nSample data initialized successfully!");
        System.out.println("  - 4 Students added");
        System.out.println("  - 3 Courses added\n");
    }
}
