public class BankAccount {
    private String accountNumber; // State
    private String ownerName; // State
    private double balance = 0.0; // State

    public void openAccount(String accNum, String owner) { // Behavior
        this.accountNumber = accNum;
        this.ownerName = owner;
    }

    public void deposit(double amount) { // Behavior
        this.balance += amount;
    }

    public boolean withdraw(double amount) { // Behavior
        if (this.balance >= amount) {
            this.balance -= amount;
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        BankAccount myAccount = new BankAccount(); // Identity
        myAccount.openAccount("101202303", "Nguyen Van A");
        myAccount.deposit(500.0);
        myAccount.withdraw(150.0);
    }
}
