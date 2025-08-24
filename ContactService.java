/**
 * Dusty Cook
 * CS320
 * 08/09/2025
 */

import java.util.HashMap;
import java.util.Map;

public class ContactService {
    private final Map<String, Contact> contacts = new HashMap<>();

    public void addContact(Contact contact) {
        if (contact == null) throw new IllegalArgumentException("Contact is null");
        String id = contact.getContactId();
        if (contacts.containsKey(id)) throw new IllegalArgumentException("ID already exists");
        contacts.put(id, contact);
    }

    public void deleteContact(String id) {
        if (!contacts.containsKey(id)) throw new IllegalArgumentException("Contact not found");
        contacts.remove(id);
    }

    public void updateFirstName(String id, String newFirst) {
        Contact c = getExisting(id);
        c.setFirstName(newFirst);
    }

    public void updateLastName(String id, String newLast) {
        Contact c = getExisting(id);
        c.setLastName(newLast);
    }

    public void updatePhone(String id, String newPhone) {
        Contact c = getExisting(id);
        c.setPhone(newPhone);
    }

    public void updateAddress(String id, String newAddress) {
        Contact c = getExisting(id);
        c.setAddress(newAddress);
    }

    public Contact getContact(String id) {
        return contacts.get(id);
    }

    private Contact getExisting(String id) {
        Contact c = contacts.get(id);
        if (c == null) throw new IllegalArgumentException("Contact not found");
        return c;
    }
}
