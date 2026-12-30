public class ContactMenu {
    private final ContactBook book = new ContactBook();
    public void run() {
        while (true) {
            System.out.println("\n========== PHONE CONTACT BOOK ==========");
            System.out.println("1 Add  2 View  3 Search  4 Delete  5 Exit");
            int choice = InputUtil.readInt("Choice: ");
            switch (choice) {
                case 1 -> ContactActions.add(book);
                case 2 -> ContactView.print(book.getAllContacts());
                case 3 -> ContactView.print(book.searchByNamePrefix(InputUtil.readText("Name prefix: ")));
                case 4 -> ContactActions.delete(book);
                case 5 -> {
                    System.out.println("Goodbye.");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
