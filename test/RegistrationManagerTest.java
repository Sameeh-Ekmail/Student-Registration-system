
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RegistrationManagerTest {

    private StudentManager studentManager;
    private CourseManager courseManager;
    private RegistrationManager registrationManager;

    private Student student;
    private Course course;

    @BeforeEach
    void setUp() {
        studentManager = new StudentManager();
        courseManager = new CourseManager();

        registrationManager = new RegistrationManager(
                studentManager, courseManager);

        student = new Student("S101", "Ahmad");
        course = new Course("CS101", "Java Programming");

        studentManager.addStudent(student);
        courseManager.addCourse(course);
    }

    @Test
    void testSuccessfulRegistration() {
        assertTrue(
                registrationManager.registerStudent("S101", "CS101")
        );

        assertEquals(
                1,
                registrationManager.getRegisteredCourses("S101").size()
        );
    }

    @Test
    void testRejectNonExistingStudent() {
        assertFalse(
                registrationManager.registerStudent("S999", "CS101")
        );
    }

    @Test
    void testRejectNonExistingCourse() {
        assertFalse(
                registrationManager.registerStudent("S101", "CS999")
        );
    }

    @Test
    void testRejectDuplicateRegistration() {
        assertTrue(
                registrationManager.registerStudent("S101", "CS101")
        );

        assertFalse(
                registrationManager.registerStudent("S101", "CS101")
        );

        assertEquals(
                1,
                registrationManager.getRegisteredCourses("S101").size()
        );
    }

    @Test
    void testRejectUnavailableCourse() {
        course.setAvailable(false);

        assertFalse(
                registrationManager.registerStudent("S101", "CS101")
        );
    }
}
