package bankingsystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AccountView view = new AccountView();
        AccountController controller = new AccountController(view);
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n🏦==== Simple Banking System Menu ====");
            System.out.println("1. Create New Account");
            System.out.println("2. View All Accounts");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Delete Account");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    controller.createAccount();
                    break;
                case 2:
                    controller.viewAllAccounts();
                    break;
                case 3:
                    System.out.print("Enter account number to deposit into: ");
                    String depositAccNum = scanner.nextLine();
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = scanner.nextDouble();
                    scanner.nextLine(); 
                    controller.deposit(depositAccNum, depositAmount);
                    break;
                case 4:
                    System.out.print("Enter account number to withdraw from: ");
                    String withdrawAccNum = scanner.nextLine();
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = scanner.nextDouble();
                    scanner.nextLine(); 
                    controller.withdraw(withdrawAccNum, withdrawAmount);
                    break;
                case 5:
                    System.out.print("Enter account number to delete: ");
                    String deleteAccNum = scanner.nextLine();
                    controller.deleteAccount(deleteAccNum);
                    break;
                case 6:
                    System.out.println("Exiting the application... Thank you!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}