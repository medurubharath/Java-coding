package com.assignment9;

import java.util.ArrayList;

class Account {

    private String accountNumber;
    private String customerName;
    private double balance;

    public Account(String accountNumber, String customerName, double balance) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposited: " + amount+  " into this account: " + accountNumber);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount+  " from this account: " + accountNumber);
        } else {
            System.out.println("Invalid amount or insufficient balance");
        }
    }

    public void displayAccount() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Balance: " + balance);
        System.out.println();
    }
}

public class Bank {

    private ArrayList<Account> accounts = new ArrayList<>();

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public void removeAccount(Account account) {
        accounts.remove(account);
    }

    public void depositMoney(Account account, double amount) {
        if (accounts.contains(account)) {
            account.deposit(amount);
        } else {
            System.out.println("Account not found");
        }
    }

    public void withdrawMoney(Account account, double amount) {
        if (accounts.contains(account)) {
            account.withdraw(amount);
        } else {
            System.out.println("Account not found");
        }
    }

    public void displayAccounts() {
        for (Account account : accounts) {
            account.displayAccount();
        }
    }

    public static void main(String[] args) {

        Bank bank = new Bank();

        Account account1 = new Account("101", "John", 5000);
        Account account2 = new Account("102", "David", 3000);

        bank.addAccount(account1);
        bank.addAccount(account2);

        System.out.println("Bank Accounts:");
        bank.displayAccounts();

        bank.depositMoney(account1, 1000);
        bank.withdrawMoney(account1, 2000);

        System.out.println("\nAfter Transactions:");
        bank.displayAccounts();

        bank.removeAccount(account2);

        System.out.println("After Removing Account:");
        bank.displayAccounts();
    }
}
