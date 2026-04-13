package finalsProjPackage2;

public class Booking {
    private static int counter = 1;

    private int id;
    private String name;
    private String contact;
    private String email;
    private String facebook;
    private String pack;
    private String date;
    private String time;
    private String payment;
    private String status;

    public Booking(String name, String contact, String email, String facebook, String pack, String date, String time) {
        this.id = counter++;
        this.name = name;
        this.contact = contact;
        this.email = email;
        this.facebook = facebook;
        this.pack = pack;
        this.date = date;
        this.time = time;
        this.payment = "Pending";
        this.status = "Reserved";
    }

    public int getId() {
        return id;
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

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFacebook() {
        return facebook;
    }

    public void setFacebook(String facebook) {
        this.facebook = facebook;
    }

    public String getPack() {
        return pack;
    }

    public void setPack(String pack) {
        this.pack = pack;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getPayment() {
        return payment;
    }

    public void setPayment(String payment) {
        this.payment = payment;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}