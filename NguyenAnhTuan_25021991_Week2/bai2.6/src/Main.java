import java.util.List;

public class Main {
    public static void main(String[] args) {
        Account customer = new Account("1234", 0.0);
        customer.addTransaction(new Transaction("0001", 5, "6:50"));
        customer.addTransaction(new Transaction("0002", 7, "9:53"));
        customer.addTransaction(new Transaction("0003", 10, "10:37"));
        List<Transaction> history = customer.getHistory();
        history.set(0, null);
        customer.showHistory();
    }
}
