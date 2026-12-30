public abstract class Contact {
    private final String name;
    private final String phone;
    private final String email;
    protected Contact(String name, String phone, String email) {
        this.name = name.trim();
        this.phone = phone.trim();
        this.email = email.trim();
    }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public abstract String getContactType();
    public abstract String getAdditionalInfoLabel();
    public abstract String getAdditionalInfo();
}
