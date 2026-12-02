package com.assignment12;
public class BankAccountMain {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        account.setAccountNumber("1234567890");
        account.setBalance(5000);

        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Balance: " + account.getBalance());
    }
}