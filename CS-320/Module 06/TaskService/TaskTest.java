import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TaskTest {

    @Test
    void testTaskId() {
        Task task = new Task("1234567890", "Read chapter", "Read chapter four");

        assertEquals("1234567890", task.getTaskId());

        assertThrows(IllegalArgumentException.class, () ->
            new Task(null, "Read chapter", "Read chapter four"));

        assertThrows(IllegalArgumentException.class, () ->
            new Task("12345678901", "Read chapter", "Read chapter four"));

        // Updating either mutable field must leave the task ID unchanged.
        task.setName("Write tests");
        task.setDescription("Write JUnit tests");
        assertEquals("1234567890", task.getTaskId());
    }

    @Test
    void testName() {
        String maxName = "12345678901234567890";
        String longName = maxName + "1";

        Task task = new Task("12345", maxName, "Read chapter four");
        assertEquals(maxName, task.getName());

        assertThrows(IllegalArgumentException.class, () ->
            new Task("12345", null, "Read chapter four"));

        assertThrows(IllegalArgumentException.class, () ->
            new Task("12345", longName, "Read chapter four"));

        task.setName("Write tests");
        assertEquals("Write tests", task.getName());

        task.setName(maxName);
        assertEquals(maxName, task.getName());

        assertThrows(IllegalArgumentException.class, () ->
            task.setName(null));
        assertEquals(maxName, task.getName());

        assertThrows(IllegalArgumentException.class, () ->
            task.setName(longName));
        assertEquals(maxName, task.getName());
    }

    @Test
    void testDescription() {
        String maxDescription = "12345678901234567890123456789012345678901234567890";
        String longDescription = maxDescription + "1";

        Task task = new Task("12345", "Read chapter", maxDescription);
        assertEquals(maxDescription, task.getDescription());

        assertThrows(IllegalArgumentException.class, () ->
            new Task("12345", "Read chapter", null));

        assertThrows(IllegalArgumentException.class, () ->
            new Task("12345", "Read chapter", longDescription));

        task.setDescription("Write JUnit tests");
        assertEquals("Write JUnit tests", task.getDescription());

        task.setDescription(maxDescription);
        assertEquals(maxDescription, task.getDescription());

        assertThrows(IllegalArgumentException.class, () ->
            task.setDescription(null));
        assertEquals(maxDescription, task.getDescription());

        assertThrows(IllegalArgumentException.class, () ->
            task.setDescription(longDescription));
        assertEquals(maxDescription, task.getDescription());
    }
}
