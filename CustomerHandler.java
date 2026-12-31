import java.util.ArrayList;
import java.util.Scanner;

public class CustomerHandler {
    public static void handleCustomerLogin(Scanner sc, ArrayList<Customer> customers, Admin admin) {
        while (true) {
            System.out.println("........Customer Login........");
            System.out.println("1. Sign Up");
            System.out.println("2. Sign In");
            System.out.println("3. Back to Main Menu");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    signUpCustomer(sc, customers, admin);
                    break;
                case 2:
                    signInCustomer(sc, customers);
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void signUpCustomer(Scanner sc, ArrayList<Customer> customers, Admin admin) {
        System.out.println("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Enter your age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter a username: ");
        String username = sc.nextLine();
        System.out.println("Enter a password: ");
        String password = sc.nextLine();
        System.out.println("Do you want to deposit an amount? 1.Yes 2.No");
        double initialBalance = (sc.nextInt() == 1) ? sc.nextDouble() : 0;

        customers.add(new Customer(name, age, username, password, initialBalance));
        admin.addActivityLog(new ActivityLog(username, "User Created", initialBalance));
        System.out.println("Signed up successfully!");
    }

    private static void signInCustomer(Scanner sc, ArrayList<Customer> customers) {
        System.out.println("Enter your username: ");
        String username = sc.nextLine();
        System.out.println("Enter your password: ");
        String password = sc.nextLine();

        for (Customer customer : customers) {
            if (customer.authenticate(username, password)) {
                System.out.println("Hello " + customer.name);
                handleCustomerOptions(sc, customer);
                return;
            }
        }
        System.out.println("Invalid credentials. Please try again.");
    }

    private static void handleCustomerOptions(Scanner sc, Customer customer) {
        while (true) {
            System.out.println("........Customer Menu........");
            System.out.println("1. Current Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transactions");
            System.out.println("5. Sign Out");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    customer.displayBalance();
                    break;
                case 2:
                    System.out.println("Enter amount to deposit: ");
                    customer.deposit(sc.nextDouble());
                    break;
                case 3:
                    System.out.println("Enter amount to withdraw: ");
                    customer.withdraw(sc.nextDouble());
                    break;
                case 4:
                    customer.viewTransactionLogs();
                    break;
                case 5:
                    System.out.println("Signed out successfully.");
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
