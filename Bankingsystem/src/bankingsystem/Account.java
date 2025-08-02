package bankingsystem;

public class Account {
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private String accountType;

    public Account() {}

    public Account(String accountNumber, String accountHolderName, double balance, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.accountType = accountType;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolderName() { return accountHolderName; }
    public double getBalance() { return balance; }
    public String getAccountType() { return accountType; }

    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public void setAccountHolderName(String accountHolderName) { this.accountHolderName = accountHolderName; }
    public void setBalance(double balance) { this.balance = balance; }
    public void setAccountType(String accountType) { this.accountType = accountType; }

    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.printf("✅ Successfully deposited $%.2f. New balance is $%.2f.\n\n", amount, this.balance);
        } else {
            System.out.println("❌ Deposit amount must be positive.\n");
        }
    }
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Withdrawal amount must be positive.\n");
            return false;
        }
        if (amount > this.balance) {
            System.out.println("❌ Insufficient funds. Cannot withdraw.\n");
            return false;
        }
        this.balance -= amount;
        System.out.printf("✅ Successfully withdrew $%.2f. New balance is $%.2f.\n\n", amount, this.balance);
        return true;
    }
}