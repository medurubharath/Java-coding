package com.assignment8;
public class CompareCharacterSequence {
    public static void main(String[] args) {
        String first = "example.com";
        String second = "Example.com";
        CharSequence sequence = new StringBuilder("example.com");

        System.out.println("Comparing " + first + " and " + sequence + ": " + first.contentEquals(sequence));
        System.out.println("Comparing " + second + " and " + sequence + ": " + second.contentEquals(sequence));
    }
}
