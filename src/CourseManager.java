import java.util.ArrayList;
import java.util.List;

/**
 * Manages courses available in the registration system.
 */
public final class CourseManager {

    /** The courses currently stored in the system. */
    private final List<Course> courses = new ArrayList<>();

    /**
     * Adds a course if its data is valid and its ID is unique.
     *
     * @param courseValue the course to add
     * @return true if the course was added; otherwise false
     */
    public boolean addCourse(final Course courseValue) {
        if (courseValue == null
                || courseValue.getCourseId() == null
                || courseValue.getCourseId().isBlank()
                || courseValue.getCourseName() == null
                || courseValue.getCourseName().isBlank()) {
            return false;
        }

        if (findCourseById(courseValue.getCourseId()) != null) {
            return false;
        }

        courses.add(courseValue);
        return true;
    }

    /**
     * Finds a course by its identifier.
     *
     * @param courseIdValue the identifier to search for
     * @return the matching course, or null if no course is found
     */
    public Course findCourseById(final String courseIdValue) {
        if (courseIdValue == null) {
            return null;
        }

        for (final Course courseValue : courses) {
            if (courseValue.getCourseId().equals(courseIdValue)) {
                return courseValue;
            }
        }

        return null;
    }

    /**
     * Returns all courses that are currently available.
     *
     * @return a list of available courses
     */
    public List<Course> getAvailableCourses() {
        final List<Course> availableCourses = new ArrayList<>();

        for (final Course courseValue : courses) {
            if (courseValue.isAvailable()) {
                availableCourses.add(courseValue);
            }
        }

        return availableCourses;
    }
}
