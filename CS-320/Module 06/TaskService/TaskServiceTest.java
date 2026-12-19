import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TaskServiceTest {

    private TaskService service;
    private Task task;

    @BeforeEach
    void setUp() {
        service = new TaskService();
        task = new Task("12345", "Read chapter", "Read chapter four");
    }

    @Test
    void testAddTask() {
        service.addTask(task);
        service.addTask(new Task("67890", "Write tests", "Write JUnit tests"));

        assertEquals("12345", service.getTask("12345").getTaskId());
        assertEquals("Read chapter", service.getTask("12345").getName());
        assertEquals("Read chapter four", service.getTask("12345").getDescription());
        assertEquals("Write tests", service.getTask("67890").getName());

        assertThrows(IllegalArgumentException.class, () ->
            service.addTask(new Task("12345", "Duplicate", "Duplicate task")));

        // Rejecting a duplicate must not overwrite the original task.
        assertEquals("Read chapter", service.getTask("12345").getName());
        assertEquals("Read chapter four", service.getTask("12345").getDescription());

        assertThrows(IllegalArgumentException.class, () ->
            service.addTask(null));
    }

    @Test
    void testDeleteTask() {
        service.addTask(task);
        service.addTask(new Task("67890", "Write tests", "Write JUnit tests"));

        service.deleteTask("12345");

        assertThrows(IllegalArgumentException.class, () ->
            service.getTask("12345"));

        // Deleting one task must not remove another task.
        assertEquals("Write tests", service.getTask("67890").getName());

        assertThrows(IllegalArgumentException.class, () ->
            service.deleteTask("12345"));
    }

    @Test
    void testUpdateName() {
        service.addTask(task);
        service.addTask(new Task("67890", "Write tests", "Write JUnit tests"));

        service.updateName("12345", "Review chapter");

        Task updated = service.getTask("12345");

        assertEquals("Review chapter", updated.getName());
        assertEquals("Read chapter four", updated.getDescription());
        assertEquals("12345", updated.getTaskId());
        assertEquals("Write tests", service.getTask("67890").getName());
    }

    @Test
    void testUpdateDescription() {
        service.addTask(task);
        service.addTask(new Task("67890", "Write tests", "Write JUnit tests"));

        service.updateDescription("12345", "Review chapter four");

        Task updated = service.getTask("12345");

        assertEquals("Review chapter four", updated.getDescription());
        assertEquals("Read chapter", updated.getName());
        assertEquals("12345", updated.getTaskId());
        assertEquals("Write JUnit tests", service.getTask("67890").getDescription());
    }

    @Test
    void testInvalidUpdates() {
        service.addTask(task);

        assertThrows(IllegalArgumentException.class, () ->
            service.updateName("12345", null));
        assertEquals("Read chapter", service.getTask("12345").getName());

        assertThrows(IllegalArgumentException.class, () ->
            service.updateName("12345", "123456789012345678901"));
        assertEquals("Read chapter", service.getTask("12345").getName());

        assertThrows(IllegalArgumentException.class, () ->
            service.updateDescription("12345", null));
        assertEquals("Read chapter four", service.getTask("12345").getDescription());

        assertThrows(IllegalArgumentException.class, () ->
            service.updateDescription("12345",
                "123456789012345678901234567890123456789012345678901"));
        assertEquals("Read chapter four", service.getTask("12345").getDescription());
    }

    @Test
    void testUpdateMissingTask() {
        service.addTask(task);

        assertThrows(IllegalArgumentException.class, () ->
            service.updateName("67890", "Review chapter"));

        assertThrows(IllegalArgumentException.class, () ->
            service.updateDescription("67890", "Review chapter four"));

        assertEquals("Read chapter", service.getTask("12345").getName());
        assertEquals("Read chapter four", service.getTask("12345").getDescription());
    }
}
