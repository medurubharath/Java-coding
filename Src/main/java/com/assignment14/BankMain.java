package com.assignment14;

import java.util.ArrayList;
interface Account {
    void deposit(double amount);
    void withdraw(double amount);
    double calculateInterest();
    double viewBalance();
}
class SavingsAccount implements Account {
    private double balance;
    public void deposit(double amount) { if (amount > 0) balance += amount; }
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) balance -= amount;
    }
    public double calculateInterest() { return balance * 0.04; }
    public double viewBalance() { return balance; }
    public void addInterest() { balance += calculateInterest(); }
}
class CurrentAccount implements Account {
    private double balance;
    public void deposit(double amount) { if (amount > 0) balance += amount; }
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) balance -= amount;
    }
    public double calculateInterest() { return 0; }
    public double viewBalance() { return balance; }
    public void chargeFee() { if (balance >= 5) balance -= 5; }
}
class Bank {
    private ArrayList<Account> accounts = new ArrayList<Account>();
    public void addAccount(Account account) { accounts.add(account); }
    public void displayBalances() {
        for (Account account : accounts) System.out.println(account.viewBalance());
    }
}
public class BankMain {
    public static void main(String[] args) {
        Bank bank = new Bank();
        SavingsAccount savings = new SavingsAccount();
        CurrentAccount current = new CurrentAccount();
        savings.deposit(1000);
        savings.withdraw(200);
        savings.addInterest();
        current.deposit(2000);
        current.withdraw(500);
        current.chargeFee();
        bank.addAccount(savings);
        bank.addAccount(current);
        bank.displayBalances();
    }
}
