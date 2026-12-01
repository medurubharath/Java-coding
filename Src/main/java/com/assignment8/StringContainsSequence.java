package com.assignment8;
public class StringContainsSequence {
    public static void main(String[] args) {
        String text = "PHP Exercises and Python Exercises";
        CharSequence sequence = "and";

        System.out.println("Original String: " + text);
        System.out.println("Specified sequence of char values: " + sequence);
        System.out.println(text.contains(sequence));
    }
}
