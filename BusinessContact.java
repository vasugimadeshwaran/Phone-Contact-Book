public class BusinessContact extends Contact {
    private final String company;
    public BusinessContact(String name, String phone, String email, String company) {
        super(name, phone, email);
        this.company = company.trim();
    }
    @Override public String getContactType() { return "Business"; }
    @Override public String getAdditionalInfoLabel() { return "Company"; }
    @Override public String getAdditionalInfo() { return company; }
}
