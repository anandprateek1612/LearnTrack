package utilities;

public class IdGenerator {
    private static int studentIdCounter = 1000;
    private static int courseIdCounter = 2000;
    private static int trainerIdCounter = 3000;
    private static int enrollmentIdCounter = 4000;


    public static int getNextStudentId() {
        return studentIdCounter++;
    }

    public static int getNextCourseId() {
        return courseIdCounter++;
    }


    public static int getNextTrainerId() {
        return trainerIdCounter++;
    }


    public static int getNextEnrollmentId() {
        return enrollmentIdCounter++;
    }

    public static void resetAllCounters() {
        studentIdCounter = 1000;
        courseIdCounter = 2000;
        trainerIdCounter = 3000;
        enrollmentIdCounter = 4000;
    }


    public static int getCurrentStudentCounter() {
        return studentIdCounter;
    }


    public static int getCurrentCourseCounter() {
        return courseIdCounter;
    }
}

