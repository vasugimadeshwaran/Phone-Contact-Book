import java.util.List;
public class ContactView {
    public static void print(List<Contact> contacts) {
        if (contacts.isEmpty()) { System.out.println("No contacts found."); return; }
        for (int i = 0; i < contacts.size(); i++) {
            Contact c = contacts.get(i);
            System.out.println("\nContact " + (i + 1) + "\nType: " + c.getContactType() + "\nName: " + c.getName()
                + "\nPhone: " + c.getPhone() + "\nEmail: " + c.getEmail()
                + "\n" + c.getAdditionalInfoLabel() + ": " + c.getAdditionalInfo());
        }
    }
}
