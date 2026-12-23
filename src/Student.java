/**
 * Represents a student in the Student Course Registration System.
 */
public final class Student {

    /** The unique identifier of the student. */
    private final String studentId;

    /** The student's name. */
    private final String name;

    /**
     * Creates a student.
     *
     * @param studentIdValue the student's unique identifier
     * @param nameValue the student's name
     */
    public Student(final String studentIdValue, final String nameValue) {
        this.studentId = studentIdValue;
        this.name = nameValue;
    }

    /**
     * Returns the student's identifier.
     *
     * @return the student identifier
     */
    public String getStudentId() {
        return studentId;
    }

    /**
     * Returns the student's name.
     *
     * @return the student name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns a readable representation of the student.
     *
     * @return the student details
     */
    @Override
    public String toString() {
        return "Student ID: " + studentId + ", Name: " + name;
    }
}
