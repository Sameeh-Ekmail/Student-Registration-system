import java.util.ArrayList;
import java.util.List;

/**
 * Handles student registrations in available courses.
 */
public final class RegistrationManager {

    /** All registrations created in the system. */
    private final List<Registration> registrations = new ArrayList<>();

    /** Manager used to look up students. */
    private final StudentManager studentManager;

    /** Manager used to look up courses. */
    private final CourseManager courseManager;

    /**
     * Creates a registration manager using the supplied managers.
     *
     * @param studentManagerValue manager used to find students
     * @param courseManagerValue manager used to find courses
     */
    public RegistrationManager(
            final StudentManager studentManagerValue,
            final CourseManager courseManagerValue) {
        this.studentManager = studentManagerValue;
        this.courseManager = courseManagerValue;
    }

    /**
     * Registers a student in a course if both exist, the course is
     * available, and the student is not already registered in it.
     *
     * @param studentIdValue the identifier of the student
     * @param courseIdValue the identifier of the course
     * @return true if registration succeeds; otherwise false
     */
    public boolean registerStudent(
            final String studentIdValue,
            final String courseIdValue) {
        if (studentIdValue == null || courseIdValue == null) {
            return false;
        }

        final Student studentValue =
                studentManager.findStudentById(studentIdValue);

        if (studentValue == null) {
            return false;
        }

        final Course courseValue =
                courseManager.findCourseById(courseIdValue);

        if (courseValue == null || !courseValue.isAvailable()) {
            return false;
        }

        for (final Registration registrationValue : registrations) {
            if (registrationValue.getStudent().getStudentId()
                    .equals(studentIdValue)
                    && registrationValue.getCourse().getCourseId()
                    .equals(courseIdValue)) {
                return false;
            }
        }

        final Registration registrationValue =
                new Registration(studentValue, courseValue);

        registrations.add(registrationValue);
        return true;
    }

    /**
     * Returns the courses registered by the specified student.
     *
     * @param studentIdValue the identifier of the student
     * @return a list of courses registered by that student
     */
    public List<Course> getRegisteredCourses(final String studentIdValue) {
        final List<Course> registeredCourses = new ArrayList<>();

        if (studentIdValue == null) {
            return registeredCourses;
        }

        for (final Registration registrationValue : registrations) {
            if (registrationValue.getStudent().getStudentId()
                    .equals(studentIdValue)) {
                registeredCourses.add(registrationValue.getCourse());
            }
        }

        return registeredCourses;
    }
}
