import java.util.ArrayList;
import java.util.List;

/**
 * Manages the students stored in the registration system.
 */
public final class StudentManager {

    /** The students currently stored in the system. */
    private final List<Student> students = new ArrayList<>();

    /**
     * Adds a student if the student data is valid and the ID is unique.
     *
     * @param studentValue the student to add
     * @return true if the student was added; otherwise false
     */
    public boolean addStudent(final Student studentValue) {
        if (studentValue == null
                || studentValue.getStudentId() == null
                || studentValue.getStudentId().isBlank()
                || studentValue.getName() == null
                || studentValue.getName().isBlank()) {
            return false;
        }

        if (findStudentById(studentValue.getStudentId()) != null) {
            return false;
        }

        students.add(studentValue);
        return true;
    }

    /**
     * Finds a student by their identifier.
     *
     * @param studentIdValue the identifier to search for
     * @return the matching student, or null if no student is found
     */
    public Student findStudentById(final String studentIdValue) {
        if (studentIdValue == null) {
            return null;
        }

        for (final Student studentValue : students) {
            if (studentValue.getStudentId().equals(studentIdValue)) {
                return studentValue;
            }
        }

        return null;
    }

    /**
     * Returns a copy of all students stored in the system.
     *
     * @return a list containing all students
     */
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }
}
