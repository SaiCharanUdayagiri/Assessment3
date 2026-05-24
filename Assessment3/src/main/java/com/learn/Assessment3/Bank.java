package com.learn.Assessment3;

public class Bank {
	 
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private String accountType;
 
    public Bank(String accountNumber, String accountHolderName, double balance, String accountType) {
 
        if (balance < 1000) {
            System.out.println("Error: Initial balance must be at least 1000");
            this.balance = 1000;
        } else {
            this.balance = balance;
        }
 
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
 
        if (accountType.equalsIgnoreCase("Savings") ||
                accountType.equalsIgnoreCase("Current")) {
 
            this.accountType = accountType;
 
        } else {
            System.out.println("Invalid account type! Setting default to Savings.");
            this.accountType = "Savings";
        }
    }
 
    public boolean deposit(double amount) {
 
        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return false;
        }
 
        if (amount > 50000) {
            System.out.println("Deposit failed! Max 50,000 allowed.");
            return false;
        }
 
        balance += amount;
 
        System.out.println("Deposited: " + amount +
                " New Balance: " + balance);
 
        return true;
    }
 
    public boolean withdraw(double amount) {
 
        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return false;
        }
 
        if (balance - amount < 1000) {
            System.out.println("Withdrawal failed! Must maintain 1000 minimum balance.");
            return false;
        }
 
        balance -= amount;
 
        System.out.println("Withdrawn: " + amount +
                " New Balance: " + balance);
 
        return true;
    }
 
    public void displayAccountInfo() {
 
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + accountHolderName);
        System.out.println("Balance: " + balance);
        System.out.println("Account Type: " + accountType);
    }
}
