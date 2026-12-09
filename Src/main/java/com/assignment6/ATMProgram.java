package com.assignment6;
import java.util.Scanner;

public class ATMProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double balance = 1000;
        while (true) {
            System.out.println("1. Balance  2. Deposit  3. Withdraw  4. Exit");
            int choice = scanner.nextInt();
            if (choice == 4) break;
            if (choice == 1) System.out.println(balance);
            else if (choice == 2 || choice == 3) {
                System.out.println("Enter amount:");
                double amount = scanner.nextDouble();
                if (amount <= 0 || Double.isNaN(amount) || Double.isInfinite(amount)) System.out.println("Invalid amount");
                else if (choice == 2) balance += amount;
                else if (amount <= balance) balance -= amount;
                else System.out.println("Insufficient balance");
            } else System.out.println("Invalid choice");
        }
    }
}
