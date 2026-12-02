package com.assignment11;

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

        if (amount > 500) {
            System.out.println("Withdrawal limit is 500");
        } else if (balance - amount < 100) {
            System.out.println("Minimum balance of 100 is required");
        } else {
            super.withdraw(amount);
        }
    }
}

class CheckingAccount extends BankAccount {

    CheckingAccount(double balance) {
        super(balance);
    }

    @Override
    void withdraw(double amount) {

        double fee = 5;

        if (amount > 1000) {
            System.out.println("Withdrawal limit is 1000");
        } else if (balance < amount + fee) {
            System.out.println("Insufficient balance");
        } else {
            balance = balance - amount - fee;
            System.out.println("Withdrawn: " + amount);
            System.out.println("Transaction Fee: " + fee);
        }
    }

    public static void main(String[] args) {

        SavingsAccount savings = new SavingsAccount(1000);
        CheckingAccount checking = new CheckingAccount(2000);

        System.out.println("Savings Account:");

        savings.deposit(200);
        savings.withdraw(400);
        savings.withdraw(600);

        System.out.println("Remaining Balance: " + savings.balance);

        System.out.println();

        System.out.println("Checking Account:");

        checking.deposit(500);
        checking.withdraw(800);
        checking.withdraw(1200);

        System.out.println("Remaining Balance: " + checking.balance);
    }
}