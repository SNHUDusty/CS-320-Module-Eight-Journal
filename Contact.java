/**
 * Dusty Cook
 * CS320
 * 08/09/2025
 */

public class Contact {
    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    private static void require(boolean condition, String message) {
        if (!condition) throw new IllegalArgumentException(message);
    }

    private static boolean isTenDigits(String s) {
        return s != null && s.matches("\\d{10}");
    }

    public Contact(String contactId, String firstName, String lastName, String phone, String address) {
        require(contactId != null && contactId.length() <= 10, "Invalid ID");
        require(firstName != null && firstName.length() <= 10, "Invalid first name");
        require(lastName != null && lastName.length() <= 10, "Invalid last name");
        require(isTenDigits(phone), "Phone must be exactly 10 digits");
        require(address != null && address.length() <= 30, "Invalid address");

        this.contactId = contactId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.address = address;
    }

    public String getContactId() { return contactId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }

    public void setFirstName(String firstName) {
        require(firstName != null && firstName.length() <= 10, "Invalid first name");
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        require(lastName != null && lastName.length() <= 10, "Invalid last name");
        this.lastName = lastName;
    }

    public void setPhone(String phone) {
        require(isTenDigits(phone), "Phone must be exactly 10 digits");
        this.phone = phone;
    }

    public void setAddress(String address) {
        require(address != null && address.length() <= 30, "Invalid address");
        this.address = address;
    }
}
