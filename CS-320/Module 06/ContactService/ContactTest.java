import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    void testContactId() {
        Contact contact = new Contact(
            "12345", "John", "Smith", "1234567890", "123 Main St");

        assertEquals("12345", contact.getContactId());

        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "John", "Smith", "1234567890", "123 Main St"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345678901", "John", "Smith",
                        "1234567890", "123 Main St"));
    }

    @Test
    void testFirstName() {
        Contact contact = new Contact(
            "12345", "John", "Smith", "1234567890", "123 Main St");

        assertEquals("John", contact.getFirstName());

        contact.setFirstName("Jane");
        assertEquals("Jane", contact.getFirstName());

        assertThrows(IllegalArgumentException.class, () ->
            contact.setFirstName(null));

        assertThrows(IllegalArgumentException.class, () ->
            contact.setFirstName("Christopher"));
    }

    @Test
    void testLastName() {
        Contact contact = new Contact(
            "12345", "John", "Smith", "1234567890", "123 Main St");

        assertEquals("Smith", contact.getLastName());

        contact.setLastName("Jones");
        assertEquals("Jones", contact.getLastName());

        assertThrows(IllegalArgumentException.class, () ->
            contact.setLastName(null));

        assertThrows(IllegalArgumentException.class, () ->
            contact.setLastName("Longlastname"));
    }

    @Test
    void testPhone() {
        Contact contact = new Contact(
            "12345", "John", "Smith", "1234567890", "123 Main St");

        assertEquals("1234567890", contact.getPhone());

        contact.setPhone("0987654321");
        assertEquals("0987654321", contact.getPhone());

        assertThrows(IllegalArgumentException.class, () ->
            contact.setPhone(null));

        assertThrows(IllegalArgumentException.class, () ->
            contact.setPhone("12345"));

        assertThrows(IllegalArgumentException.class, () ->
            contact.setPhone("12345678901"));

        assertThrows(IllegalArgumentException.class, () ->
            contact.setPhone("123456789A"));
    }

    @Test
    void testAddress() {
        Contact contact = new Contact(
            "12345", "John", "Smith", "1234567890", "123 Main St");

        assertEquals("123 Main St", contact.getAddress());

        contact.setAddress("456 Oak Ave");
        assertEquals("456 Oak Ave", contact.getAddress());

        assertThrows(IllegalArgumentException.class, () ->
            contact.setAddress(null));

        assertThrows(IllegalArgumentException.class, () ->
            contact.setAddress("This address is longer than thirty characters"));
    }
}