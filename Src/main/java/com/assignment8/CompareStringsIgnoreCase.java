package com.assignment8;
public class CompareStringsIgnoreCase {
    public static void main(String[] args) {
        String first = "This is exercise 1";
        String second = "This is Exercise 1";
        int comparison = first.compareToIgnoreCase(second);
        String relationship;

        if (comparison < 0) {
            relationship = "less than";
        } else if (comparison > 0) {
            relationship = "greater than";
        } else {
            relationship = "equal to";
        }

        System.out.println("String 1: " + first);
        System.out.println("String 2: " + second);
        System.out.println("\"" + first + "\" is " + relationship + " \"" + second + "\"");
    }
}
