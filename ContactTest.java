/**
 * Dusty Cook
 * CS320
 * 08/09/2025
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {

    @Test
    void testValidContact() {
        Contact c = new Contact("123", "Melanie", "Cook", "4807885487", "29855 N Beggars");
        assertEquals("123", c.getContactId());
        assertEquals("Melanie", c.getFirstName());
        assertEquals("Cook", c.getLastName());
        assertEquals("4807885487", c.getPhone());
        assertEquals("29855 N Beggars", c.getAddress());
    }

    @Test
    void testInvalidId() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "Melanie", "Cook", "4807885487", "29855 N Beggars"));
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345678901", "Melanie", "Cook", "4807885487", "29855 N Beggars"));
    }

    @Test
    void testInvalidNames() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", null, "Cook", "4807885487", "addr"));
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Melanie", null, "4807885487", "addr"));
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "FirstNameTooLong", "Cook", "4807885487", "addr"));
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Melanie", "LastNameTooLong", "4807885487", "addr"));
    }

    @Test
    void testInvalidPhone() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Melanie", "Cook", null, "addr"));
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Melanie", "Cook", "123", "addr"));
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Melanie", "Cook", "123456789X", "addr"));
    }

    @Test
    void testInvalidAddress() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Melanie", "Cook", "4807885487", null));
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Melanie", "Cook", "4807885487",
                        "This address is definitely more than thirty characters long"));
    }

    @Test
    void testSetters() {
        Contact c = new Contact("1", "Melanie", "Cook", "4807885487", "addr");
        c.setFirstName("Mel");
        c.setLastName("C");
        c.setPhone("1234567890");
        c.setAddress("123 Main St");
        assertEquals("Mel", c.getFirstName());
        assertEquals("C", c.getLastName());
        assertEquals("1234567890", c.getPhone());
        assertEquals("123 Main St", c.getAddress());
    }

    @Test
    void testSetterValidation() {
        Contact c = new Contact("1", "A", "B", "1234567890", "addr");
        assertThrows(IllegalArgumentException.class, () -> c.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> c.setLastName("LastNameTooLong"));
        assertThrows(IllegalArgumentException.class, () -> c.setPhone("notdigits"));
        assertThrows(IllegalArgumentException.class, () -> c.setAddress(null));
    }
}
