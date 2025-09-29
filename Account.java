import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Account model: stores id, holder name, balance and transaction history.
 */
public class Account {
    private final int id;
    private String name;
    private double balance;
    private final List<String> transactions = new ArrayList<>();

    public Account(int id, String name, double initialDeposit) {
        this.id = id;
        this.name = name;
        this.balance = Math.max(0, initialDeposit);
        if (initialDeposit > 0) {
            addTransaction("Initial deposit", initialDeposit);
        }
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getBalance() { return balance; }

    // Deposit amount (returns true if successful)
    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        balance += amount;
        addTransaction("Deposit", amount);
        return true;
    }

    // Withdraw amount if sufficient funds (returns true if successful)
    public boolean withdraw(double amount) {
        if (amount <= 0) return false;
        if (amount > balance) return false; // insufficient funds
        balance -= amount;
        addTransaction("Withdraw", amount);
        return true;
    }

    // Record transaction with timestamp
    private void addTransaction(String type, double amount) {
        String entry = String.format("%s | %s | Amount: %.2f | Balance: %.2f",
                LocalDateTime.now(), type, amount, balance);
        transactions.add(entry);
    }

    // Get transaction history (read-only copy)
    public List<String> getTransactionHistory() {
        return new ArrayList<>(transactions);
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Balance: %.2f", id, name, balance);
    }
}
