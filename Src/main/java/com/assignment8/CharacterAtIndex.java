package com.assignment8;
public class CharacterAtIndex {
    public static void main(String[] args) {
        String text = "Java Exercises!";
        int firstIndex = 0;
        int secondIndex = 10;

        System.out.println("Original String = " + text);
        System.out.println("The character at position " + firstIndex + " is " + text.charAt(firstIndex));
        System.out.println("The character at position " + secondIndex + " is " + text.charAt(secondIndex));
    }
}
