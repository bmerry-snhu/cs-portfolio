import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class AppointmentTest {

    private Date futureDate;
    private Date pastDate;

    private static final String MAX_DESCRIPTION =
        "12345678901234567890123456789012345678901234567890";

    @BeforeEach
    void setUp() {
        futureDate = Date.from(
            Instant.now().plus(1, ChronoUnit.DAYS));

        pastDate = Date.from(
            Instant.now().minus(1, ChronoUnit.DAYS));
    }

    @Test
    void testAppointmentCreation() {
        Appointment appointment = new Appointment(
            "12345", futureDate, "Annual physical");

        assertEquals("12345", appointment.getAppointmentId());
        assertEquals(futureDate, appointment.getAppointmentDate());
        assertEquals("Annual physical", appointment.getDescription());
    }

    @Test
    void testAppointmentIdMaximumLength() {
        Appointment appointment = new Appointment(
            "1234567890", futureDate, "Annual physical");

        assertEquals("1234567890", appointment.getAppointmentId());
    }

    @Test
    void testAppointmentIdTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Appointment(
                "12345678901", futureDate, "Annual physical"));
    }

    @Test
    void testAppointmentIdNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Appointment(
                null, futureDate, "Annual physical"));
    }

    @Test
    void testAppointmentDateInPast() {
        assertThrows(IllegalArgumentException.class, () ->
            new Appointment(
                "12345", pastDate, "Annual physical"));
    }

    @Test
    void testAppointmentDateNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Appointment(
                "12345", null, "Annual physical"));
    }

    @Test
    void testDescriptionMaximumLength() {
        Appointment appointment = new Appointment(
            "12345", futureDate, MAX_DESCRIPTION);

        assertEquals(MAX_DESCRIPTION, appointment.getDescription());
    }

    @Test
    void testDescriptionTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Appointment(
                "12345", futureDate, MAX_DESCRIPTION + "1"));
    }

    @Test
    void testDescriptionNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Appointment(
                "12345", futureDate, null));
    }

    @Test
    void testAppointmentDateConstructorCopy() {
        long originalTime = futureDate.getTime();

        Appointment appointment = new Appointment(
            "12345", futureDate, "Annual physical");

        // Attempt to invalidate the date through the original reference.
        futureDate.setTime(pastDate.getTime());

        assertEquals(
            originalTime, appointment.getAppointmentDate().getTime());
    }

    @Test
    void testAppointmentDateGetterCopy() {
        long originalTime = futureDate.getTime();

        Appointment appointment = new Appointment(
            "12345", futureDate, "Annual physical");

        // Attempt to invalidate the date through the getter.
        Date retrievedDate = appointment.getAppointmentDate();
        retrievedDate.setTime(pastDate.getTime());

        assertEquals(
            originalTime, appointment.getAppointmentDate().getTime());
    }
}
