package finalsProjPackage2;

import java.util.ArrayList;

public class DataStore {
    public static ArrayList<Admin> admins = new ArrayList<Admin>();
    public static ArrayList<Customer> customers = new ArrayList<Customer>();
    public static ArrayList<Booking> bookings = new ArrayList<Booking>();

    static {
        admins.add(new Admin("owner", "1234"));
        customers.add(new Customer("Juan Dela Cruz", "09123456789", "juan@gmail.com", "juan.fb", "1234"));
    }
}