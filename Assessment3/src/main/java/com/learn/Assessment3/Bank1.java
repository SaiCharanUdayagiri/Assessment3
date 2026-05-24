package com.learn.Assessment3;

import java.util.Scanner;

public class Bank1 {
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        System.out.println("=== Create Bank Account ===");
 
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();
 
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();
 
        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();
        sc.nextLine();
 
        System.out.print("Enter Account Type (Savings/Current): ");
        String type = sc.nextLine();
 
        Bank acc = new Bank(accNo, name, balance, type);
 
        acc.displayAccountInfo();
 
        System.out.print("\nEnter amount to deposit: ");
        double depositAmount = sc.nextDouble();
 
        acc.deposit(depositAmount);
 
        System.out.print("\nEnter amount to withdraw: ");
        double withdrawAmount = sc.nextDouble();
 
        acc.withdraw(withdrawAmount);
 
        acc.displayAccountInfo();
 
        sc.close();
    }
}
 
