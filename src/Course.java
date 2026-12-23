/**
 * Represents a course that students can register for.
 */
public final class Course {

    /** The unique identifier of the course. */
    private final String courseId;

    /** The name of the course. */
    private final String courseName;

    /** Indicates whether the course is available for registration. */
    private boolean available;

    /**
     * Creates a course that is available by default.
     *
     * @param courseIdValue the course identifier
     * @param courseNameValue the course name
     */
    public Course(final String courseIdValue, final String courseNameValue) {
        this.courseId = courseIdValue;
        this.courseName = courseNameValue;
        this.available = true;
    }

    /**
     * Returns the course identifier.
     *
     * @return the course identifier
     */
    public String getCourseId() {
        return courseId;
    }

    /**
     * Returns the course name.
     *
     * @return the course name
     */
    public String getCourseName() {
        return courseName;
    }

    /**
     * Checks whether the course is available.
     *
     * @return true if the course is available; otherwise false
     */
    public boolean isAvailable() {
        return available;
    }

    /**
     * Updates the course availability.
     *
     * @param availableValue true to make the course available
     */
    public void setAvailable(final boolean availableValue) {
        this.available = availableValue;
    }

    /**
     * Returns a readable representation of the course.
     *
     * @return the course details
     */
    @Override
    public String toString() {
        return "Course ID: " + courseId
                + ", Course Name: " + courseName;
    }
}
