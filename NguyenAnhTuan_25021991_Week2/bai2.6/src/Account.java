import java.util.ArrayList;
import java.util.List;

public class Account {
    private String accountId;
    private double balance;
    private List<Transaction> history;

    public Account(String id, double balance) {
        this.accountId = id;
        this.balance = balance;
        this.history = new ArrayList<>();
    }

    public void addTransaction(Transaction transaction) {
        history.add(transaction);
    }

    public void showHistory() {
        for(Transaction transaction : history) {
            transaction.display();
        }
    }

    public List<Transaction> getHistory() {
        return new ArrayList<>(history);
    }
}
