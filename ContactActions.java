public class ContactActions {
    public static void add(ContactBook book) {
        int type = InputUtil.readInt("1 Personal or 2 Business: ");
        String name = InputUtil.readText("Name: "), phone = InputUtil.readText("Phone: ");
        if (book.phoneNumberExists(phone)) { System.out.println("Duplicate phone number."); return; }
        String email = InputUtil.readText("Email: ");
        Contact contact;
        if (type == 1) contact = new PersonalContact(name, phone, email, InputUtil.readText("Address: "));
        else contact = new BusinessContact(name, phone, email, InputUtil.readText("Company: "));
        book.addContact(contact); System.out.println("Contact saved.");
    }
    public static void delete(ContactBook book) {
        Contact removed = book.deleteByPhoneNumber(InputUtil.readText("Phone to delete: "));
        System.out.println(removed == null ? "Contact not found." : "Contact deleted.");
    }
}
