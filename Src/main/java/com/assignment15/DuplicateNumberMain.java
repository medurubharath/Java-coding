package com.assignment15;

import java.util.Scanner;

public class DuplicateNumberMain {

    public static void checkDuplicates(int[] numbers) throws Exception {

        for (int i = 0; i < numbers.length; i++) {

            for (int j = i + 1; j < numbers.length; j++) {

                if (numbers[i] == numbers[j]) {
                    throw new Exception("Duplicate number found: " + numbers[i]);
                }
            }
        }

        System.out.println("No duplicate numbers found");
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of elements:");
        int n = scanner.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter the numbers:");

        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }

        try {
            checkDuplicates(numbers);
        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}