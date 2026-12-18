
package org.gauravkothale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Bank bank = new Bank();

        int choice;

        do {

            System.out.println("=== BANK MANAGMENT SYSTEM===");
            System.out.println("1. Open Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. List Accounts");
            System.out.println("5. Quit");

            System.out.println("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.println("Enter account holder name : ");
                    String name = sc.nextLine();

                    Account newAccount = bank.openAccount(name);

                    System.out.println("Account open successfully");
                    System.out.println("Account NUmber:" + newAccount.getAccountNumber());
                    break;

                case 2:
                    System.out.println("Enter account number:");
                    double depositAccNo = sc.nextDouble();

                    Account depositAccount = bank.findAccount(depositAccNo);

                    if (depositAccount != null) {

                        System.out.println("Enter deposit amount: ");
                        double depositAmount = sc.nextDouble();

                        if (depositAmount > 0) {
                            depositAccount.deposit(depositAmount);
                            System.out.println("Deposit successfully");
                            System.out.println("Current Balance" + depositAccount.getBalance());
                        }

                        else {
                            System.out.println("Invalid deposit amount");
                        }

                    }
                    else {
                        System.out.println("Invalid Account not found");
                    }
                    break;

                case 3:
                    System.out.println("Enter account number");
                    double withdrawAccNo = sc.nextDouble();

                    Account withdrawAccount = bank.findAccount(withdrawAccNo);

                    if (withdrawAccount != null) {
                        System.out.println("Enter withdrawal amount: ");
                        double withdrawAmount = sc.nextDouble();

                        if (withdrawAmount > 0 && withdrawAmount <= withdrawAccount.getBalance()) {
                            withdrawAccount.withdraw(withdrawAmount);
                            System.out.println("Withdraw successfully");
                            System.out.println("Current Balance:" + withdrawAccount.getBalance());

                        }
                        else {
                            System.out.println("Invalid withdrawal amount or Insufficient Balance");

                        }

                    }

                    else {
                        System.out.println("Invalid Account not found");
                    }
                    break;

                case 4:
                    System.out.println("\n=== ALL BANK ACCOUNTS ===");

                    for (Account acc : bank.listAccounts()) {
                        System.out.println(
                                "Account Number:" + acc.getAccountNumber() +
                                        "| Holder:" + acc.getHolderName() +
                                        "| Balance: " + acc.getBalance()
                        );
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using our banking system");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again");
            }

        } while (choice != 5);

        sc.close();
    }
}
