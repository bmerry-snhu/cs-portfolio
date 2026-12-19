import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService service;
    private Contact contact;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        contact = new Contact(
            "12345", "John", "Smith", "1234567890", "123 Main St");
    }

    @Test
    void testAddContact() {
        service.addContact(contact);

        assertEquals("John",
                     service.getContact("12345").getFirstName());

        assertThrows(IllegalArgumentException.class, () ->
            service.addContact(new Contact(
                "12345", "Jane", "Jones", "0987654321", "456 Oak Ave")));
    }

    @Test
    void testDeleteContact() {
        service.addContact(contact);
        service.deleteContact("12345");

        assertThrows(IllegalArgumentException.class, () ->
            service.getContact("12345"));
    }

    @Test
    void testUpdateContact() {
        service.addContact(contact);

        service.updateFirstName("12345", "Jane");
        service.updateLastName("12345", "Jones");
        service.updatePhone("12345", "0987654321");
        service.updateAddress("12345", "456 Oak Ave");

        Contact updated = service.getContact("12345");

        assertEquals("Jane", updated.getFirstName());
        assertEquals("Jones", updated.getLastName());
        assertEquals("0987654321", updated.getPhone());
        assertEquals("456 Oak Ave", updated.getAddress());

        // The contact ID should remain unchanged.
        assertEquals("12345", updated.getContactId());
    }
}