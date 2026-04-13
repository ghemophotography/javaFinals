package finalsProjPackage2;

public class Customer extends User {
    private String name;
    private String contact;
    private String email;
    private String facebook;

    public Customer(String name, String contact, String email, String facebook, String password) {
        super(password);
        this.name = name;
        this.contact = contact;
        this.email = email;
        this.facebook = facebook;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getEmail() {
        return email;
    }

    public String getFacebook() {
        return facebook;
    }

    public void setFacebook(String facebook) {
        this.facebook = facebook;
    }
}