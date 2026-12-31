public class ActivityLog {
    private String username;
    private String action;
    private double amount;

    public ActivityLog(String username, String action, double amount) {
        this.username = username;
        this.action = action;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "User: " + username + ", Action: " + action + ", Amount: $" + amount;
    }
}
