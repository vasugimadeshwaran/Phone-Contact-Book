import java.util.*;
public class ContactBook {
    private final List<Contact> contacts = new ArrayList<>();
    public boolean addContact(Contact contact) {
        if (phoneNumberExists(contact.getPhone())) return false;
        contacts.add(contact); return true;
    }
    public boolean phoneNumberExists(String phone) {
        for (Contact contact : contacts)
            if (contact.getPhone().equalsIgnoreCase(phone.trim())) return true;
        return false;
    }
    public List<Contact> getAllContacts() { return new ArrayList<>(contacts); }
    public List<Contact> searchByNamePrefix(String prefix) {
        List<Contact> matches = new ArrayList<>();
        for (Contact contact : contacts)
            if (contact.getName().toLowerCase().startsWith(prefix.trim().toLowerCase())) matches.add(contact);
        return matches;
    }
    public Contact deleteByPhoneNumber(String phone) {
        for (int i = 0; i < contacts.size(); i++)
            if (contacts.get(i).getPhone().equalsIgnoreCase(phone.trim())) return contacts.remove(i);
        return null;
    }
}
