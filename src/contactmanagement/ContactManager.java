package contactmanagement;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages the list of contacts — add, view, search, update, and delete.
 */
public class ContactManager {

    private List<Contact> contacts;

    public ContactManager() {
        this.contacts = new ArrayList<>();
    }

    // ─── Add Contact ────────────────────────────────────────────────────────────
    public boolean addContact(String name, String phoneNumber, String emailAddress) {
        if (findContact(name) != null) {
            return false; // Duplicate name
        }
        contacts.add(new Contact(name, phoneNumber, emailAddress));
        return true;
    }

    // ─── View All Contacts ───────────────────────────────────────────────────────
    public List<Contact> getAllContacts() {
        return new ArrayList<>(contacts);
    }

    public boolean isEmpty() {
        return contacts.isEmpty();
    }

    // ─── Search Contact ──────────────────────────────────────────────────────────
    public Contact findContact(String name) {
        for (Contact c : contacts) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }

    // ─── Update Contact ──────────────────────────────────────────────────────────
    public boolean updateContact(String name, String newPhone, String newEmail) {
        Contact c = findContact(name);
        if (c == null) {
            return false;
        }
        if (newPhone  != null && !newPhone.isBlank())  c.setPhoneNumber(newPhone);
        if (newEmail  != null && !newEmail.isBlank())  c.setEmailAddress(newEmail);
        return true;
    }

    // ─── Delete Contact ──────────────────────────────────────────────────────────
    public boolean deleteContact(String name) {
        Contact c = findContact(name);
        if (c == null) {
            return false;
        }
        contacts.remove(c);
        return true;
    }

    // ─── Contact Count ───────────────────────────────────────────────────────────
    public int getContactCount() {
        return contacts.size();
    }
}

// javac -d out src\contactmanagement\*.java
// java -cp out contactmanagement.ContactApp