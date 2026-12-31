import java.util.ArrayList;

public class Admin extends User {
    private ArrayList<ActivityLog> activityLogs;

    public Admin(String username, String password) {
        super(username, password);  // Call parent class constructor for username and password
        this.activityLogs = new ArrayList<>();
    }

    public void addActivityLog(ActivityLog log) {
        activityLogs.add(log);
    }

    public void viewActivityLogs() {
        System.out.println("Activity Logs:");
        for (ActivityLog log : activityLogs) {
            System.out.println(log);
        }
    }

    public void viewRegisteredUsers(ArrayList<Customer> customers) {
        System.out.println("Registered Users:");
        for (Customer customer : customers) {
            System.out.println("Username: " + customer.username + ", Name: " + customer.name + ", Age: " + customer.age + ", Balance: $" + customer.getBalance());
        }
    }

    public void searchUser(ArrayList<Customer> customers, String username) {
        for (Customer customer : customers) {
            if (customer.username.equals(username)) {
                System.out.println("User Found:");
                System.out.println("Username: " + customer.username + ", Name: " + customer.name + ", Age: " + customer.age + ", Balance: $" + customer.getBalance());
                return;
            }
        }
        System.out.println("User not found.");
    }

    public void removeUser(ArrayList<Customer> customers, String username) {
        for (Customer customer : customers) {
            if (customer.username.equals(username)) {
                customers.remove(customer);
                System.out.println("User '" + username + "' removed successfully.");
                addActivityLog(new ActivityLog(username, "User Removed", 0));
                return;
            }
        }
        System.out.println("User not found.");
    }
}
