package com.assignment6;

import java.util.Scanner;

public class NumberToWord {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String number = scanner.next();

        String[] words = {"Zero", "One", "Two", "Three",
                          "Four", "Five", "Six", "Seven",
                          "Eight", "Nine"};

        for (int i = 0; i < number.length(); i++) {

            int digit = number.charAt(i) - '0';

            System.out.print(words[digit] + " ");
        }
    }
}