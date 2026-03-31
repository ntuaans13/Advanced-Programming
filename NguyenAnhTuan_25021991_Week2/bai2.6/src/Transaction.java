public class Transaction {
    private final String transactionId, timestamp;
    private final double amount;

    public Transaction(String transactionId, double amount, String timestamp) {
        this.transactionId = transactionId;
        this.timestamp = timestamp;
        this.amount = amount;
    }

    public void display() {
        System.out.println(transactionId + " " + amount + " " + timestamp);
    }
}
