# LearnTrack Project Summary

## Project Overview
LearnTrack is a comprehensive Java learning project demonstrating core OOP concepts through a menu-based console application for managing Students, Courses, and Enrollments.

## Project Structure

```
LearnTrack/
├── src/
│   ├── Main.java (Menu-driven application)
│   ├── constants/
│   │   ├── AppConstants.java
│   │   └──  MenuOptions.java
│   ├── entities/
│   │   ├── Person.java         (Base class)
│   │   ├── Student.java        (extends Person)
│   │   ├── Trainer.java        (extends Person)
│   │   ├── Course.java
│   │   ├── EnrollmentStatus.java (ENUM)
│   │   └── Enrollment.java
│   ├── services/
│   │   ├── StudentService.java    (CRUD + overloading, exception handling)
│   │   ├── CourseService.java     (CRUD + overloading, exception handling)
│   │   └── EnrollmentService.java (validation + management)
│   ├── utilities/
│   │   ├── InputValidator.java  (input validation)
│   │   └── IdGenerator.java (static methods)
│   ├── exceptions/
│   │   └── EntityNotFoundException.java (custom exception)
│   ├── entities/
│   │   ├── Person.java         (Base class)
│   │   ├── Student.java        (extends Person)
│   └── docs/
│   │   ├── Design_Notes.md
│   │   ├── Setup_Instructions.md
│   │   ├── JVM_Basics.md
│   │   └── README.md
```

## Core Features Implemented

### 1. Encapsulation
- Private fields with public getters/setters
- Service classes hide implementation details
- Data access controlled through methods

### 2. Inheritance
- Student extends Person
- Trainer extends Person
- Person is the base class with shared attributes

### 3. Polymorphism
- Method overriding: getDisplayName() in Student and Trainer
- Different behavior based on object type
- Inheritance of methods from Person

### 4. Constructor Overloading
- Student has 3 constructors:
  - `Student()` - default constructor
  - `Student(int id, String firstName, String lastName, String batch, boolean active)`
  - `Student(int id, String firstName, String lastName, String email, String batch, boolean active)`

### 5. Method Overloading
Examples in StudentService:
- `addStudent(String firstName, String lastName, String batch)`
- `addStudent(String firstName, String lastName, String email, String batch)`
- `addStudent(Student student)`

- `removeStudent(int studentId)`
- `removeStudent(String firstName, String lastName)`
- `removeStudent(Student student)`

- `updateStudent(int studentId, boolean active)`
- `updateStudent(int studentId, String email)`
- `updateStudent(int studentId, String batch, boolean active)`
- `updateStudent(int studentId, String firstName, String lastName, String email, String batch, boolean active)`

- `listStudents()`
- `listStudents(String batch)`

Same pattern repeated in CourseService

### 6. Static Methods & Fields
IdGenerator utility with static:
- Fields: studentIdCounter, courseIdCounter, trainerIdCounter, enrollmentIdCounter
- Methods: getNextStudentId(), getNextCourseId(), getNextTrainerId(), getNextEnrollmentId()

### 7. Collections & ArrayLists
- StudentService: ArrayList<Student>
- CourseService: ArrayList<Course>
- EnrollmentService: ArrayList<Enrollment>

### 8. Error Handling
- Try-catch blocks for NumberFormatException
- Null checks for non-existent records
- Validation of enrollment status
- Prevention of duplicate enrollments
- Empty field validation

### 9. Exception Handling
- Introduced `EntityNotFoundException` for consistent error handling.
- Used in `StudentService` and `CourseService` to handle cases where entities are not found.
- Example:
  ```java
  public Student getStudent(int studentId) throws EntityNotFoundException {
      for (Student student : studentList) {
          if (student.getId() == studentId) {
              return student;
          }
      }
      throw new EntityNotFoundException("Student with ID " + studentId + " not found");
  }
  ```

## Application Features

### Student Management
| Feature | Status | Details |
|---------|--------|---------|
| Add Student | | With/without email, auto ID |
| View All | | Formatted list with count |
| Search by ID | | Displays full details |
| Deactivate | | Sets active=false (soft delete) |
| Update | | Multiple update methods |

### Course Management
| Feature | Status | Details |
|---------|--------|---------|
| Add Course | | Auto ID generation |
| View All | | All courses |
| Toggle Status | | Activate/Deactivate |
| Update | | Multiple update methods |

### Enrollment Management
| Feature | Status | Details |
|---------|--------|---------|
| Enroll Student | | Validates student & course |
| View by Student | | Listed with course details |
| Update Status | | ACTIVE/COMPLETED/CANCELLED |
| Prevent Duplicates | | Checks existing enrollment |

## OOP Concepts Demonstrated

### Concept | Example | Location
|---------|---------|----------
| **Encapsulation** | Private ArrayList with public methods | StudentService.java
| **Inheritance** | Student extends Person | Student.java
| **Polymorphism** | getDisplayName() override | Student.java, Trainer.java
| **Constructor Overloading** | 3 Student constructors | Student.java
| **Method Overloading** | 3+ versions of addStudent | StudentService.java
| **Static Members** | IdGenerator counters/methods | IdGenerator.java
| **Collections** | ArrayList management | All Services
| **Error Handling** | Try-catch, validation | UI.Main.java, Services
| **Abstraction** | Service layer pattern | All Services
| **Composition** | EnrollmentService uses StudentService | EnrollmentService.java

## Code Quality Metrics

### Code Organization
✓ Separation of concerns (UI vs Business Logic)
✓ Single Responsibility Principle
✓ DRY (Don't Repeat Yourself)
✓ Meaningful variable names
✓ Proper exception handling
✓ Input validation
✓ User-friendly error messages

## How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Terminal/Command Prompt

### Compilation
```bash
cd D:\Intellij\LearnTrack
javac src/UI.Main.java src/entities/*.java src/utilities/*.java src/services/*.java
```

### Execution
```bash
java -cp src UI.Main
```

### Sample Output
```
✓ Sample data initialized successfully!
  - 4 Students added
  - 3 Courses added

╔════════════════════════════════════════════╗
║    LEARNTRACK - MANAGEMENT SYSTEM         ║
╠════════════════════════════════════════════╣
║  1. Student Management                     ║
║  2. Course Management                      ║
║  3. Enrollment Management                  ║
║  4. Exit                                   ║
╚════════════════════════════════════════════╝
Select an option: 
```

## Sample Data Initialization

### Pre-loaded Students
- John Doe (john@example.com, Batch2024)
- Jane Smith (jane@example.com, Batch2024)
- Alice Johnson (alice@example.com, Batch2025)
- Bob Williams (bob@example.com, Batch2023)

### Pre-loaded Courses
- Java Basics (8 weeks)
- Python Advanced (10 weeks)
- Web Development (12 weeks)

## Design Patterns Used

1. **Service Layer Pattern**
   - Separates business logic from UI
   - StudentService, CourseService, EnrollmentService

2. **Repository Pattern (with ArrayList)**
   - Services manage data collections
   - CRUD operations centralized

3. **Validation Pattern**
   - Input validation in UI.Main
   - Business logic validation in Services
   - Duplicate prevention

4. **Factory Pattern**
   - IdGenerator creates unique IDs
   - Services create entities with generated IDs

## Documentation Files

- **Setup_Instructions.md**: JDK setup and Hello World verification
- **JVM_Basics.md**: Explanation of JDK, JRE, JVM, bytecode

## Key Takeaways

**Encapsulation**: Services hide data and expose clean interfaces
**Inheritance**: Student and Trainer share Person attributes
**Polymorphism**: Same method name, different behavior
**Overloading**: Flexible methods for different scenarios
**Error Handling**: Graceful handling of invalid input
**Menu-Driven**: User-friendly navigation
**In-Memory Storage**: ArrayList-based data persistence
**Static Utilities**: Helper classes for common operations
**Input Validation**: Both UI and business logic validation
**Code Organization**: Clean separation of concerns

## Future Enhancements

1. **Persistence**
   - File I/O (JSON/XML)
   - Database integration (SQL)

2. **Advanced Features**
   - Trainer management
   - Assignment and grading
   - Report generation
   - Search and filtering

3. **User Experience**
   - Web interface using Spring Boot
   - Mobile app

4. **Architecture**
   - Design patterns (Observer, Strategy)
   - Dependency injection
   - Configuration management

## Dependencies

- **Java 8+**: Core language
- **Standard Library**: Scanner, ArrayList, LocalDate
- **No External Libraries**: Pure Java implementation

## Conclusion

LearnTrack is a comprehensive demonstration of Java OOP principles in a real-world application context. The menu-driven interface provides hands-on experience with user input handling, data management, and service-oriented architecture. This project serves as an excellent foundation for understanding how to build scalable Java applications.
