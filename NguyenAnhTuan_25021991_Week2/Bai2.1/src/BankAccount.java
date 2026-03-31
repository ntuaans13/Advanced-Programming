public class BankAccount {
    private final String accountNumber;
    private String ownerName;
    private double balance;

    public BankAccount(String accNum, String name, double value) {
        this.accountNumber = accNum;
        this.ownerName = name;
        if (value < 0) {
            System.err.println("Invalid value");
        }
        this.balance = value;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.err.println("Invalid deposit amount");
            return;
        }
        this.balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount < 0) {
            System.err.println("Withdrawal amount must be positive");
            return false;
        }
        if (amount > this.balance) {
            System.err.println("Insufficient balance");
            return false;
        }
        this.balance -= amount;
        return true;
    }

    public double getBalance() {
        return this.balance;
    }

    public static void main(String[] args) {
        BankAccount myAccount = new BankAccount("25021991", "Anh Tuan", 13);
        myAccount.deposit(500.0);
        myAccount.withdraw(-650.0);
        System.out.println(myAccount.getBalance());
    }
}
