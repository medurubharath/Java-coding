package com.assignment6;
import java.util.Scanner;

public class AutobiographicalNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        String s = scanner.next();
        int[] counts = new int[10];
        boolean valid = s.length() <= 10 && s.matches("[0-9]+");
        if (valid) {
            for (int i = 0; i < s.length(); i++) counts[s.charAt(i)-'0']++;
            for (int i = 0; i < 10; i++) {
                int expected = i < s.length() ? s.charAt(i)-'0' : 0;
                if (counts[i] != expected) valid = false;
            }
        }
        System.out.println((valid) ? "Autobiographical Number" : "Not a Autobiographical Number");
    }
}
