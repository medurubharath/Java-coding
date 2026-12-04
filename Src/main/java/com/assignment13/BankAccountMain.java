package com.assignment13;

abstract class BankAccount {
    abstract void deposit(double amount);
    abstract void withdraw(double amount);
}

class SavingsAccount extends BankAccount {
    double balance = 1000;

    @Override
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Balance: " + balance);
        }
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && amount + 0 <= balance) {
            balance = balance - amount - 0;
            System.out.println("Balance: " + balance);
        } else {
            System.out.println("Invalid withdrawal or insufficient balance");
        }
    }
}

class CurrentAccount extends BankAccount {
    double balance = 1000;

    @Override
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Balance: " + balance);
        }
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && amount + 5 <= balance) {
            balance = balance - amount - 5;
            System.out.println("Balance: " + balance);
        } else {
            System.out.println("Invalid withdrawal or insufficient balance");
        }
    }
}

public class BankAccountMain {
    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount();
        CurrentAccount current = new CurrentAccount();
        System.out.println("Savings Account:");
        savings.deposit(500);
        savings.withdraw(200);
        System.out.println("Current Account:");
        current.deposit(500);
        current.withdraw(200);
    }
}
