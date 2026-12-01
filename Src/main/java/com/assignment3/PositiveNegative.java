package com.assignment3;
import java.util.Scanner;

public class PositiveNegative {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Input number: ");
        int number = scanner.nextInt();

        if (number > 0) {
            System.out.println("Number is positive");
        } 
        else if (number < 0) {
            System.out.println("Number is negative");
        } 
        else {
            System.out.println("Number is zero");
        }
    }
}
