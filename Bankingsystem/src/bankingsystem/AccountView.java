package bankingsystem;

import java.util.List;
import java.util.Scanner;

public class AccountView {
    private final Scanner scanner = new Scanner(System.in);

    public void displayAllAccounts(List<Account> accounts) {
        System.out.println("\n-------- All Bank Accounts --------");
        for (Account account : accounts) {
            System.out.println("Account Number: " + account.getAccountNumber());
            System.out.println("Holder Name: " + account.getAccountHolderName());
            System.out.println("Account Type: " + account.getAccountType());
            System.out.printf("Current Balance: $%.2f\n", account.getBalance());
            System.out.println("---------------------------------");
        }
    }

    public Account getNewAccountInfo() {
        Account account = new Account();
        System.out.println("------- Enter New Account Details -------");
        System.out.print("Enter Account Holder Name: ");
        account.setAccountHolderName(scanner.nextLine());
        System.out.print("Enter Account Type (e.g., Savings, Checking): ");
        account.setAccountType(scanner.nextLine());
        System.out.print("Enter Initial Deposit Amount: ");
        account.setBalance(scanner.nextDouble());
        scanner.nextLine(); // Consume the newline character
        return account;
    }
}