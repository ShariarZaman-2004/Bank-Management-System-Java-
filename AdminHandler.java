import java.util.ArrayList;
import java.util.Scanner;

public class AdminHandler {
    public static void handleAdminLogin(Scanner sc, ArrayList<Customer> customers, Admin admin) {
        System.out.println("........Admin Login........");
        System.out.println("Enter admin username: ");
        String username = sc.nextLine();
        System.out.println("Enter admin password: ");
        String password = sc.nextLine();

        if (admin.authenticate(username, password)) {
            handleAdminOptions(sc, customers, admin);
        } else {
            System.out.println("Invalid admin credentials.");
        }
    }

    private static void handleAdminOptions(Scanner sc, ArrayList<Customer> customers, Admin admin) {
        while (true) {
            System.out.println("........Admin Panel........");
            System.out.println("1. View Registered Users");
            System.out.println("2. Search for a User");
            System.out.println("3. Remove a User");
            System.out.println("4. View Activity Logs");
            System.out.println("5. Exit Admin Panel");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    admin.viewRegisteredUsers(customers);
                    break;
                case 2:
                    System.out.println("Enter username: ");
                    admin.searchUser(customers, sc.nextLine());
                    break;
                case 3:
                    System.out.println("Enter username to remove: ");
                    admin.removeUser(customers, sc.nextLine());
                    break;
                case 4:
                    admin.viewActivityLogs();
                    break;
                case 5:
                    System.out.println("Exiting admin panel.");
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
