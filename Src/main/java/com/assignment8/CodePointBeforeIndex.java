package com.assignment8;
public class CodePointBeforeIndex {
    public static void main(String[] args) {
        String text = "ramaresource.com";
        int firstIndex = 1;
        int secondIndex = 11;

        System.out.println("Original String : " + text);
        System.out.println("Character(unicode point) = " + text.codePointBefore(firstIndex));
        System.out.println("Character(unicode point) = " + text.codePointBefore(secondIndex));
    }
}
