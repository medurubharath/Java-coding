package com.assignment6;
import java.util.Scanner;

public class AlternatePrimeNumbers {
    static boolean prime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        int count = 0;
        for (int i = 2; i <= n; i++) {
            if (prime(i)) {
                if (count % 2 == 0) System.out.print(i + " ");
                count++;
            }
        }
    }
}
