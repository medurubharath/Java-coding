package com.assignment8;
public class ConcatenateStrings {
    public static void main(String[] args) {
        String first = "PHP Exercises and";
        String second = "Python Exercises";
        String combined = first.concat(" ").concat(second);

        System.out.println("String 1: " + first);
        System.out.println("String 2: " + second);
        System.out.println("The concatenated string: " + combined);
    }
}
