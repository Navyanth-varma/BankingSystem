package bankingsystem;

import java.util.ArrayList;
import java.util.List;

public class AccountController {
    private final List<Account> accounts = new ArrayList<>();
    private final AccountView view;
    private long nextAccountNumber = 1001; 

    public AccountController(AccountView view) {
        this.view = view;
        accounts.add(new Account(String.valueOf(nextAccountNumber++), "Alice Smith", 5000.00, "Savings"));
        accounts.add(new Account(String.valueOf(nextAccountNumber++), "Bob Johnson", 1500.75, "Checking"));
    }

    private Account findAccountByNumber(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    public void createAccount() {
        Account newAccount = view.getNewAccountInfo();
        newAccount.setAccountNumber(String.valueOf(nextAccountNumber++));
        accounts.add(newAccount);
        System.out.println("✅ Account created successfully! New account number is " + newAccount.getAccountNumber() + ".\n");
    }

    public void viewAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("\nNo accounts in the system.\n");
        } else {
            view.displayAllAccounts(accounts);
        }
    }

    public void deposit(String accountNumber, double amount) {
        Account account = findAccountByNumber(accountNumber);
        if (account != null) {
            account.deposit(amount);
        } else {
            System.out.println("❌ Account with number " + accountNumber + " not found.\n");
        }
    }

    public void withdraw(String accountNumber, double amount) {
        Account account = findAccountByNumber(accountNumber);
        if (account != null) {
            account.withdraw(amount);
        } else {
            System.out.println("❌ Account with number " + accountNumber + " not found.\n");
        }
    }

    public void deleteAccount(String accountNumber) {
        boolean removed = accounts.removeIf(account -> account.getAccountNumber().equals(accountNumber));
        if (removed) {
            System.out.println("🗑️ Account deleted successfully!\n");
        } else {
            System.out.println("❌ Account with number " + accountNumber + " not found.\n");
        }
    }
}