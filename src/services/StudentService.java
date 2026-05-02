package services;

import entities.Student;
import exceptions.EntityNotFoundException;
import utilities.IdGenerator;
import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private List<Student> studentList = new ArrayList<>();


    public Student addStudent(String firstName, String lastName, String batch) {
        Student student = new Student(
                IdGenerator.getNextStudentId(),
                firstName,
                lastName,
                batch,
                true
        );
        studentList.add(student);
        System.out.println("Added student: " + student.getDisplayName());
        return student;
    }

    public Student addStudent(String firstName, String lastName, String email, String batch) {
        Student student = new Student(
                IdGenerator.getNextStudentId(),
                firstName,
                lastName,
                email,
                batch,
                true
        );
        studentList.add(student);
        System.out.println("Added student: " + student.getDisplayName());
        return student;
    }


     public boolean removeStudent(int studentId) throws EntityNotFoundException {
        Student student = getStudent(studentId);
        boolean removed = studentList.remove(student);
        if (removed) {
            System.out.println("Removed student with ID: " + studentId);
        }
        return removed;
    }

    public boolean updateStudent(int studentId, boolean active) throws EntityNotFoundException {
        Student student = getStudent(studentId);
        student.setActive(active);
        System.out.println("Updated student " + studentId + " active status to: " + active);
        return true;
    }

    public void listStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students found");
            return;
        }
        System.out.println("\n===== ALL STUDENTS (" + studentList.size() + ") =====");
        for (int i = 0; i < studentList.size(); i++) {
            System.out.println((i + 1) + ". " + studentList.get(i));
        }
    }

     public void listStudents(String batch) {
        List<Student> batchStudents = new ArrayList<>();
        for (Student student : studentList) {
            if (student.getBatch().equalsIgnoreCase(batch)) {
                batchStudents.add(student);
            }
        }

        if (batchStudents.isEmpty()) {
            System.out.println("\nNo students found in batch: " + batch);
            return;
        }

        System.out.println("\n===== STUDENTS IN BATCH: " + batch + " (" + batchStudents.size() + ") =====");
        for (int i = 0; i < batchStudents.size(); i++) {
            System.out.println((i + 1) + ". " + batchStudents.get(i));
        }
    }

    public Student getStudent(int studentId) throws EntityNotFoundException {
        for (Student student : studentList) {
            if (student.getId() == studentId) {
                return student;
            }
        }
        throw new EntityNotFoundException("Student with ID " + studentId + " not found");
    }


}