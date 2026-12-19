import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class AppointmentServiceTest {

    private AppointmentService service;
    private Appointment appointment;
    private Date futureDate;

    @BeforeEach
    void setUp() {
        service = new AppointmentService();

        futureDate = Date.from(
            Instant.now().plus(1, ChronoUnit.DAYS));

        appointment = new Appointment(
            "12345", futureDate, "Annual physical");
    }

    @Test
    void testAddAppointment() {
        service.addAppointment(appointment);

        assertSame(appointment, service.getAppointment("12345"));
    }

    @Test
    void testAddMultipleAppointments() {
        Appointment secondAppointment = new Appointment(
            "67890", futureDate, "Dental cleaning");

        service.addAppointment(appointment);
        service.addAppointment(secondAppointment);

        assertSame(appointment, service.getAppointment("12345"));
        assertSame(secondAppointment, service.getAppointment("67890"));
    }

    @Test
    void testAddDuplicateAppointment() {
        service.addAppointment(appointment);

        Appointment duplicate = new Appointment(
            "12345", futureDate, "Dental cleaning");

        assertThrows(IllegalArgumentException.class, () ->
            service.addAppointment(duplicate));

        // Verify that the original appointment was not overwritten.
        assertSame(appointment, service.getAppointment("12345"));
    }

    @Test
    void testAddNullAppointment() {
        assertThrows(IllegalArgumentException.class, () ->
            service.addAppointment(null));
    }

    @Test
    void testDeleteAppointment() {
        Appointment secondAppointment = new Appointment(
            "67890", futureDate, "Dental cleaning");

        service.addAppointment(appointment);
        service.addAppointment(secondAppointment);

        service.deleteAppointment("12345");

        assertThrows(IllegalArgumentException.class, () ->
            service.getAppointment("12345"));

        // Verify that the unrelated appointment was not affected.
        assertSame(secondAppointment, service.getAppointment("67890"));
    }

    @Test
    void testDeleteNonexistentAppointment() {
        service.addAppointment(appointment);

        assertThrows(IllegalArgumentException.class, () ->
            service.deleteAppointment("99999"));

        // Verify that the failed deletion did not affect stored data.
        assertSame(appointment, service.getAppointment("12345"));
    }

    @Test
    void testGetNonexistentAppointment() {
        assertThrows(IllegalArgumentException.class, () ->
            service.getAppointment("99999"));
    }

    @Test
    void testReuseDeletedAppointmentId() {
        service.addAppointment(appointment);
        service.deleteAppointment("12345");

        Appointment replacement = new Appointment(
            "12345", futureDate, "Follow-up appointment");

        service.addAppointment(replacement);

        assertSame(replacement, service.getAppointment("12345"));
    }
}
