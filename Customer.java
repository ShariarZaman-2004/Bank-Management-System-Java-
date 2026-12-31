import java.util.ArrayList;

public class Customer extends User {
    String name;
    int age;
    private double balance;  // private balance
    private ArrayList<String> transactionLogs;

    public Customer(String name, int age, String username, String password, double balance) {
        super(username, password);  // Call parent class constructor for username and password
        this.name = name;
        this.age = age;
        this.balance = balance;
        this.transactionLogs = new ArrayList<>();
        this.transactionLogs.add("Initial Deposit: $" + balance);
    }

    public void displayBalance() {
        System.out.println("Your current balance is $" + balance + ".");
    }

    public void deposit(double amount) {
        balance += amount;
        transactionLogs.add("Deposited: $" + amount);
        System.out.println("Deposit successful. Your updated balance is $" + balance + ".");
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient funds.");
        } else {
            balance -= amount;
            transactionLogs.add("Withdrew: $" + amount);
            System.out.println("Withdrawal successful. Your updated balance is $" + balance + ".");
        }
    }

    public void viewTransactionLogs() {
        System.out.println("Transaction Logs:");
        for (String log : transactionLogs) {
            System.out.println(log);
        }
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }
}
