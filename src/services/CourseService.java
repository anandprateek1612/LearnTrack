package services;

import entities.Course;
import exceptions.EntityNotFoundException;
import utilities.IdGenerator;
import java.util.ArrayList;
import java.util.List;

public class CourseService {
    private List<Course> courseList = new ArrayList<>();


    public Course addCourse(String courseName, String description, int durationInWeeks) {
        Course course = new Course(
            IdGenerator.getNextCourseId(),
            courseName,
            description,
            durationInWeeks,
            true
        );
        courseList.add(course);
        System.out.println("Added course: " + courseName);
        return course;
    }

    public boolean addCourse(Course course) {
        if (course == null) {
            System.out.println("Cannot add null course");
            return false;
        }
        if (course.getId() == 0) {
            course.setId(IdGenerator.getNextCourseId());
        }
        boolean added = courseList.add(course);
        if (added) {
            System.out.println("Added course: " + course.getCourseName());
        }
        return added;
    }


    public boolean removeCourse(int courseId) {
        boolean removed = courseList.removeIf(c -> c.getId() == courseId);
        if (removed) {
            System.out.println("Removed course with ID: " + courseId);
        } else {
            System.out.println("Course with ID " + courseId + " not found");
        }
        return removed;
    }


    public boolean updateCourse(int courseId, boolean active) {
        for (Course course : courseList) {
            if (course.getId() == courseId) {
                course.setActive(active);
                System.out.println("Updated course " + courseId + " active status to: " + active);
                return true;
            }
        }
        System.out.println("Course with ID " + courseId + " not found");
        return false;
    }


    public boolean updateCourse(int courseId, String courseName, String description) {
        for (Course course : courseList) {
            if (course.getId() == courseId) {
                course.setCourseName(courseName);
                course.setDescription(description);
                System.out.println("Updated course " + courseId + " name and description");
                return true;
            }
        }
        System.out.println("Course with ID " + courseId + " not found");
        return false;
    }

    public boolean updateCourse(int courseId, int durationInWeeks, boolean active) {
        for (Course course : courseList) {
            if (course.getId() == courseId) {
                course.setDurationInWeeks(durationInWeeks);
                course.setActive(active);
                System.out.println("Updated course " + courseId + " duration to: " + durationInWeeks + " weeks, active: " + active);
                return true;
            }
        }
        System.out.println("Course with ID " + courseId + " not found");
        return false;
    }

    public void listCourses() {
        if (courseList.isEmpty()) {
            System.out.println("No courses found");
            return;
        }
        System.out.println("\n===== ALL COURSES (" + courseList.size() + ") =====");
        for (int i = 0; i < courseList.size(); i++) {
            System.out.println((i + 1) + ". " + courseList.get(i));
        }
    }

    public void listActiveCourses() {
        List<Course> activeCourses = new ArrayList<>();
        for (Course course : courseList) {
            if (course.isActive()) {
                activeCourses.add(course);
            }
        }

        if (activeCourses.isEmpty()) {
            System.out.println("\nNo active courses found");
            return;
        }

        System.out.println("\n===== ACTIVE COURSES (" + activeCourses.size() + ") =====");
        for (int i = 0; i < activeCourses.size(); i++) {
            System.out.println((i + 1) + ". " + activeCourses.get(i));
        }
    }

//    public void listCoursesByDuration(int minWeeks, int maxWeeks) {
//        List<Course> filteredCourses = new ArrayList<>();
//        for (Course course : courseList) {
//            if (course.getDurationInWeeks() >= minWeeks && course.getDurationInWeeks() <= maxWeeks) {
//                filteredCourses.add(course);
//            }
//        }
//
//        if (filteredCourses.isEmpty()) {
//            System.out.println("\nNo courses found with duration between " + minWeeks + " and " + maxWeeks + " weeks");
//            return;
//        }
//
//        System.out.println("\n===== COURSES WITH DURATION " + minWeeks + "-" + maxWeeks + " WEEKS (" + filteredCourses.size() + ") =====");
//        for (int i = 0; i < filteredCourses.size(); i++) {
//            System.out.println((i + 1) + ". " + filteredCourses.get(i));
//        }
//    }

    public Course getCourse(int courseId) throws EntityNotFoundException {
        for (Course course : courseList) {
            if (course.getId() == courseId) {
                return course;
            }
        }
        throw new EntityNotFoundException("Course with ID " + courseId + " not found");
    }

    public Course getCourse(String courseName) {
        for (Course course : courseList) {
            if (course.getCourseName().equalsIgnoreCase(courseName)) {
                return course;
            }
        }
        return null;
    }


    public int getTotalActiveCourses() {
        return (int) courseList.stream().filter(Course::isActive).count();
    }


//    public void clearAllCourses() {
//        courseList.clear();
//        System.out.println("Cleared all courses");
//    }
}

