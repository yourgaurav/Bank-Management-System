package org.gauravkothale;

public class Account {

    private double accountNumber;
    private String holderName;
    private double balance;

    public Account(double accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public double getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double bal) {
        if (bal > 0) {
            balance += bal;
        }
    }

    public void withdraw(double bal) {
        if (bal > 0 && bal <= balance) {
            balance -= bal;
        } else {
            System.out.println("Insufficient balance");
        }
    }
}