
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CourseManagerTest {

    private CourseManager courseManager;

    @BeforeEach
    void setUp() {
        courseManager = new CourseManager();
    }

    @Test
    void testAddCourseSuccessfully() {
        Course course = new Course("CS101", "Java Programming");

        assertTrue(courseManager.addCourse(course));
        assertNotNull(courseManager.findCourseById("CS101"));
    }

    @Test
    void testRejectDuplicateCourseId() {
        Course first = new Course("CS101", "Java");
        Course second = new Course("CS101", "Python");

        assertTrue(courseManager.addCourse(first));
        assertFalse(courseManager.addCourse(second));
    }

    @Test
    void testRejectNullCourse() {
        assertFalse(courseManager.addCourse(null));
    }

    @Test
    void testDisplayOnlyAvailableCourses() {
        Course available = new Course("CS101", "Java");
        Course unavailable = new Course("CS102", "Python");

        unavailable.setAvailable(false);

        courseManager.addCourse(available);
        courseManager.addCourse(unavailable);

        assertEquals(1, courseManager.getAvailableCourses().size());
        assertTrue(courseManager.getAvailableCourses().contains(available));
    }
}
