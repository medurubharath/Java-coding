package com.assignment5;

import java.util.Scanner;

public class ArmstrongNumber {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int original = number;
        int sum = 0;
        int digits = String.valueOf(number).length();

        while (number > 0) {

            int digit = number % 10;
            sum = sum + (int) Math.pow(digit, digits);
            number = number / 10;
        }

        if (original == sum) {
            System.out.println(original + " is an Armstrong number");
        } else {
            System.out.println(original + " is not an Armstrong number");
        }
    }
}
