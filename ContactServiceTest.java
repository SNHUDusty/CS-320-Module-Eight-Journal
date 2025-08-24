/**
 * Dusty Cook
 * CS320
 * 08/09/2025
 */

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactServiceTest {

    private ContactService service;
    private Contact contact;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        contact = new Contact("001", "Melanie", "Cook", "4807885487", "29855 N Beggars");
        service.addContact(contact);
    }

    @Test
    void testAddDuplicateIdFails() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(contact));
    }

    @Test
    void testDeleteContact() {
        service.deleteContact("001");
        assertNull(service.getContact("001"));
    }

    @Test
    void testDeleteMissingIdFails() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("NOPE"));
    }

    @Test
    void testUpdateFields() {
        service.updateFirstName("001", "Mel");
        service.updateLastName("001", "C");
        service.updatePhone("001", "1234567890");
        service.updateAddress("001", "123 Main St");
        Contact c = service.getContact("001");
        assertEquals("Mel", c.getFirstName());
        assertEquals("C", c.getLastName());
        assertEquals("1234567890", c.getPhone());
        assertEquals("123 Main St", c.getAddress());
    }

    @Test
    void testUpdateRejectsInvalidValues() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("001", "LastNameTooLong"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("001", "bad"));
    }

    @Test
    void testUpdateMissingIdFails() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("NOPE", "X"));
    }
}
