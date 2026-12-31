import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Customer> customers = new ArrayList<>();
        Admin admin = new Admin("admin", "admin123");

        while (true) {
            System.out.println("\t\t\t\t\t\t\t\t.........WELCOME.........");
            System.out.println("........Main Menu........");
            System.out.println("1. Customer Login");
            System.out.println("2. Admin Login");
            System.out.println("3. About Us");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    CustomerHandler.handleCustomerLogin(sc, customers, admin);
                    break;
                case 2:
                    AdminHandler.handleAdminLogin(sc, customers, admin);
                    break;
                case 3:
                System.out.println("1. Name: Anjom Sium\n" + "\t ID: 0242310005101764");
                System.out.println("2. Name: Md. Nasif Oasi Mahin\n" + "\t ID: 0242310005101741");
                System.out.println("3. Name: MD Mahadi Hasan\n" + "\t  ID: 0242310005101444");
                System.out.println("4. Name: MD. Taksimul Hasan Dip\n" + "\t ID: 0242310005101094");
                System.out.println("5. Name: Md Shariar zaman\n" + "\t ID: 0242310005101647");
                    break;
                case 4:
                    System.out.println("Thank you for using our system. Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
