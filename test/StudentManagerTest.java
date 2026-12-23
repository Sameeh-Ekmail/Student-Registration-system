
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StudentManagerTest {

    private StudentManager studentManager;

    @BeforeEach
    void setUp() {
        studentManager = new StudentManager();
    }

    @Test
    void testAddStudentSuccessfully() {
        Student student = new Student("S101", "Ahmad");

        assertTrue(studentManager.addStudent(student));
        assertNotNull(studentManager.findStudentById("S101"));
    }

    @Test
    void testRejectDuplicateStudentId() {
        Student first = new Student("S101", "Ahmad");
        Student second = new Student("S101", "Ali");

        assertTrue(studentManager.addStudent(first));
        assertFalse(studentManager.addStudent(second));
    }

    @Test
    void testRejectNullStudent() {
        assertFalse(studentManager.addStudent(null));
    }

    @Test
    void testFindNonExistingStudent() {
        assertNull(studentManager.findStudentById("S999"));
    }
}
