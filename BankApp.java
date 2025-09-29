import java.util.List;
import java.util.Scanner;

/**
 * CLI app for bank operations: create, view, deposit, withdraw, transactions, delete.
 */
public class BankApp {
    private static final Bank bank = new Bank();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("===== Bank Account Simulation =====");
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1 -> createAccount();
                case 2 -> viewAccounts();
                case 3 -> deposit();
                case 4 -> withdraw();
                case 5 -> viewTransactions();
                case 6 -> deleteAccount();
                case 7 -> {
                    System.out.println("Exiting... Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("1. Create Account");
        System.out.println("2. View Accounts");
        System.out.println("3. Deposit");
        System.out.println("4. Withdraw");
        System.out.println("5. View Transaction History");
        System.out.println("6. Delete Account");
        System.out.println("7. Exit");
    }

    // Safe input helpers (reads line and parses)
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try { return Integer.parseInt(line); }
            catch (NumberFormatException e) { System.out.println("Enter a valid integer."); }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try { return Double.parseDouble(line); }
            catch (NumberFormatException e) { System.out.println("Enter a valid number."); }
        }
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    // Menu actions
    private static void createAccount() {
        System.out.println("--- Create Account ---");
        int id = readInt("Enter Account ID: ");
        if (bank.getAccountById(id) != null) {
            System.out.println("Account ID already exists.");
            return;
        }
        String name = readString("Enter Account Holder Name: ");
        double initial = readDouble("Enter initial deposit (0 for none): ");
        Account acc = new Account(id, name, initial);
        bank.createAccount(acc);
        System.out.println("Account created: " + acc);
    }

    private static void viewAccounts() {
        System.out.println("--- All Accounts ---");
        List<Account> list = bank.getAllAccounts();
        if (list.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        for (Account a : list) {
            System.out.println(a);
        }
    }

    private static void deposit() {
        System.out.println("--- Deposit ---");
        int id = readInt("Enter Account ID: ");
        Account a = bank.getAccountById(id);
        if (a == null) {
            System.out.println("Account not found.");
            return;
        }
        double amt = readDouble("Enter amount to deposit: ");
        boolean ok = a.deposit(amt);
        System.out.println(ok ? "Deposit successful. New balance: " + a.getBalance() : "Deposit failed (enter positive amount).");
    }

    private static void withdraw() {
        System.out.println("--- Withdraw ---");
        int id = readInt("Enter Account ID: ");
        Account a = bank.getAccountById(id);
        if (a == null) {
            System.out.println("Account not found.");
            return;
        }
        double amt = readDouble("Enter amount to withdraw: ");
        boolean ok = a.withdraw(amt);
        if (ok) System.out.println("Withdraw successful. New balance: " + a.getBalance());
        else System.out.println("Withdraw failed (insufficient funds or invalid amount).");
    }

    private static void viewTransactions() {
        System.out.println("--- Transaction History ---");
        int id = readInt("Enter Account ID: ");
        Account a = bank.getAccountById(id);
        if (a == null) {
            System.out.println("Account not found.");
            return;
        }
        List<String> tx = a.getTransactionHistory();
        if (tx.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        for (String s : tx) {
            System.out.println(s);
        }
    }

    private static void deleteAccount() {
        System.out.println("--- Delete Account ---");
        int id = readInt("Enter Account ID to delete: ");
        Account a = bank.getAccountById(id);
        if (a == null) {
            System.out.println("Account not found.");
            return;
        }
        if (a.getBalance() != 0) {
            System.out.println("Cannot delete account with non-zero balance. Withdraw funds first.");
            return;
        }
        boolean ok = bank.deleteAccount(id);
        System.out.println(ok ? "Account deleted." : "Delete failed.");
    }
}
