package com.assignment15;

import java.io.File;
import java.util.Scanner;

public class PositiveNumberMain {

    public static void checkNumbers(String fileName) throws Exception {

        File file = new File(fileName);
        Scanner scanner = new Scanner(file);

        while (scanner.hasNextInt()) {

            int number = scanner.nextInt();

            if (number > 0) {
                throw new Exception("Positive number found: " + number);
            }

            System.out.println(number);
        }
    }

    public static void main(String[] args) {

        try {
            checkNumbers("numbers.txt");
        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}