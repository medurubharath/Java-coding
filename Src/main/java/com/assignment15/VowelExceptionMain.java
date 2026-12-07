package com.assignment15;

import java.util.Scanner;

public class VowelExceptionMain {

    public static void checkVowels(String str) throws Exception {

        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {

                System.out.println("String contains vowels");
                return;
            }
        }

        throw new Exception("String does not contain vowels");
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = scanner.nextLine();

        try {
            checkVowels(str);
        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}