package com.assignment10;

class BankAccount {

    double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    void withdraw(double amount) {
        balance = balance - amount;
        System.out.println("Withdrawn: " + amount);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    void withdraw(double amount) {

        if (balance - amount < 100) {
            System.out.println("Minimum balance of 100 is required");
        } else {
            super.withdraw(amount);
        }
    }

    public static void main(String[] args) {

        SavingsAccount account = new SavingsAccount(500);

        account.deposit(200);
        account.withdraw(300);
        account.withdraw(350);

        System.out.println("Remaining balance: " + account.balance);
    }
}