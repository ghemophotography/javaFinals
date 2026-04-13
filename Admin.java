package finalsProjPackage2;

public class Admin extends User {
    private String username;

    public Admin(String username, String password) {
        super(password);
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}
