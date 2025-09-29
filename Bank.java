import java.util.ArrayList;
import java.util.List;

/**
 * Bank manages multiple accounts (create, find, delete, list).
 */
public class Bank {
    private final List<Account> accounts = new ArrayList<>();

    // Create account if ID not used
    public boolean createAccount(Account acc) {
        if (findAccountIndexById(acc.getId()) != -1) return false;
        accounts.add(acc);
        return true;
    }

    // Find account by ID (returns null if not found)
    public Account getAccountById(int id) {
        int idx = findAccountIndexById(id);
        return idx == -1 ? null : accounts.get(idx);
    }

    // Delete account by ID; return true if removed
    public boolean deleteAccount(int id) {
        int idx = findAccountIndexById(id);
        if (idx == -1) return false;
        accounts.remove(idx);
        return true;
    }

    // Get all accounts (copy)
    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts);
    }

    // Helper: find index by ID
    private int findAccountIndexById(int id) {
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getId() == id) return i;
        }
        return -1;
    }
}
