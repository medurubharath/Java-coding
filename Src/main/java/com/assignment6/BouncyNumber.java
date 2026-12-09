package com.assignment6;
import java.util.Scanner;

public class BouncyNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        String s = String.valueOf(n);
        boolean up = false, down = false;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) > s.charAt(i-1)) up = true;
            if (s.charAt(i) < s.charAt(i-1)) down = true;
        }
        System.out.println((n > 0 && up && down) ? "Bouncy Number" : "Not a Bouncy Number");
    }
}
