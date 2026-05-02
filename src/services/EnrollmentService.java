package services;

import entities.EnrollmentStatus;
import entities.Enrollment;
import entities.Student;
import entities.Course;
import exceptions.EntityNotFoundException;
import utilities.IdGenerator;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
    private List<Enrollment> enrollmentList = new ArrayList<>();
    private StudentService studentService;
    private CourseService courseService;

    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }


    public Enrollment enrollStudent(int studentId, int courseId) throws EntityNotFoundException {
        if (studentService.getStudent(studentId) == null) {
            System.out.println("Student with ID " + studentId + " not found");
            return null;
        }

        if (courseService.getCourse(courseId) == null) {
            System.out.println("Course with ID " + courseId + " not found");
            return null;
        }
        for (Enrollment e : enrollmentList) {
            if (e.getStudentId() == studentId && e.getCourseId() == courseId) {
                System.out.println("Student is already enrolled in this course");
                return null;
            }
        }

        Enrollment enrollment = new Enrollment(
            IdGenerator.getNextEnrollmentId(),
            studentId,
            courseId,
            LocalDate.now(),
            EnrollmentStatus.ACTIVE
        );
        enrollmentList.add(enrollment);
        System.out.println("Student " + studentId + " enrolled in course " + courseId);
        return enrollment;
    }

    public List<Enrollment> getEnrollmentsByStudent(int studentId) {
        List<Enrollment> studentEnrollments = new ArrayList<>();
        for (Enrollment enrollment : enrollmentList) {
            if (enrollment.getStudentId() == studentId) {
                studentEnrollments.add(enrollment);
            }
        }
        return studentEnrollments;
    }

    public List<Enrollment> getEnrollmentsByCourse(int courseId) {
        List<Enrollment> courseEnrollments = new ArrayList<>();
        for (Enrollment enrollment : enrollmentList) {
            if (enrollment.getCourseId() == courseId) {
                courseEnrollments.add(enrollment);
            }
        }
        return courseEnrollments;
    }

    public boolean updateEnrollmentStatus(int enrollmentId, String status) {
        if (!isValidStatus(status)) {
            System.out.println("Invalid status. Use: ACTIVE, COMPLETED, CANCELLED");
            return false;
        }

        for (Enrollment enrollment : enrollmentList) {
            if (enrollment.getId() == enrollmentId) {
                enrollment.setStatus(EnrollmentStatus.valueOf(status));
                System.out.println("Enrollment " + enrollmentId + " status updated to: " + status);
                return true;
            }
        }
        System.out.println("Enrollment with ID " + enrollmentId + " not found");
        return false;
    }

    public boolean removeEnrollment(int enrollmentId) {
        boolean removed = enrollmentList.removeIf(e -> e.getId() == enrollmentId);
        if (removed) {
            System.out.println("Enrollment " + enrollmentId + " removed");
        } else {
            System.out.println("Enrollment with ID " + enrollmentId + " not found");
        }
        return removed;
    }

    public void listAllEnrollments() throws EntityNotFoundException {
        if (enrollmentList.isEmpty()) {
            System.out.println("No enrollments found");
            return;
        }
        System.out.println("\n===== ALL ENROLLMENTS (" + enrollmentList.size() + ") =====");
        for (int i = 0; i < enrollmentList.size(); i++) {
            Enrollment e = enrollmentList.get(i);
            Student student = studentService.getStudent(e.getStudentId());
            Course course = courseService.getCourse(e.getCourseId());
            String studentName = (student != null) ? student.getFirstName() + " " + student.getLastName() : "Unknown";
            String courseName = (course != null) ? course.getCourseName() : "Unknown";
            System.out.println((i + 1) + ". ID: " + e.getId() + " | Student: " + studentName + " | Course: " + courseName + " | Status: " + e.getStatus() + " | Date: " + e.getEnrollmentDate());
        }
    }

    public void listStudentEnrollments(int studentId) throws EntityNotFoundException {
        Student student = studentService.getStudent(studentId);
        if (student == null) {
            System.out.println("Student with ID " + studentId + " not found");
            return;
        }

        List<Enrollment> enrollments = getEnrollmentsByStudent(studentId);
        if (enrollments.isEmpty()) {
            System.out.println("\nStudent " + student.getFirstName() + " " + student.getLastName() + " has no enrollments");
            return;
        }

        System.out.println("\n===== ENROLLMENTS FOR " + student.getFirstName().toUpperCase() + " " + student.getLastName().toUpperCase() + " =====");
        for (int i = 0; i < enrollments.size(); i++) {
            Enrollment e = enrollments.get(i);
            Course course = courseService.getCourse(e.getCourseId());
            String courseName = (course != null) ? course.getCourseName() : "Unknown";
            System.out.println((i + 1) + ". ID: " + e.getId() + " | Course: " + courseName + " | Status: " + e.getStatus() + " | Enrolled: " + e.getEnrollmentDate());
        }
    }


    private boolean isValidStatus(String status) {
        return status.equalsIgnoreCase("ACTIVE") || status.equalsIgnoreCase("COMPLETED") || status.equalsIgnoreCase("CANCELLED");
    }

    public Enrollment getEnrollment(int enrollmentId) {
        for (Enrollment enrollment : enrollmentList) {
            if (enrollment.getId() == enrollmentId) {
                return enrollment;
            }
        }
        return null;
    }
}

