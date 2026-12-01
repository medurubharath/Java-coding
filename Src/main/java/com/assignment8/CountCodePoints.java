package com.assignment8;
public class CountCodePoints {
    public static void main(String[] args) {
        String text = "ramaresource.com";
        int start = 0;
        int end = 9;

        System.out.println("Original String : " + text);
        System.out.println("Codepoint count = " + text.codePointCount(start, end));
    }
}
