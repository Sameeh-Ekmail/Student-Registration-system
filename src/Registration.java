import java.time.LocalDate;

/**
 * Represents a student's registration in a course.
 */
public final class Registration {

    /** The student associated with this registration. */
    private final Student student;

    /** The course associated with this registration. */
    private final Course course;

    /** The date on which the registration was created. */
    private final LocalDate registrationDate;

    /**
     * Creates a registration and records the current date.
     *
     * @param studentValue the student being registered
     * @param courseValue the selected course
     */
    public Registration(
            final Student studentValue,
            final Course courseValue) {
        this.student = studentValue;
        this.course = courseValue;
        this.registrationDate = LocalDate.now();
    }

    /**
     * Returns the student associated with this registration.
     *
     * @return the registered student
     */
    public Student getStudent() {
        return student;
    }

    /**
     * Returns the course associated with this registration.
     *
     * @return the selected course
     */
    public Course getCourse() {
        return course;
    }

    /**
     * Returns the date of this registration.
     *
     * @return the registration date
     */
    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    /**
     * Returns a readable representation of the registration.
     *
     * @return the registration details
     */
    @Override
    public String toString() {
        return "Student: " + student.getName()
                + " (" + student.getStudentId() + ")"
                + ", Course: " + course.getCourseName()
                + " (" + course.getCourseId() + ")"
                + ", Date: " + registrationDate;
    }
}
