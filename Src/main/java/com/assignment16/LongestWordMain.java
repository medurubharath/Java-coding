package com.assignment16;

import java.io.*;
import java.util.*;

public class LongestWordMain {
    public static void main(String[] args) throws IOException {
        String longest = "";
        try (Scanner scanner = new Scanner(new File("C:\\Users\\medur\\Downloads\\aaa\\Java-coding\\Src\\main\\java\\com\\assignment16\\sample.txt"))) {
            while (scanner.hasNext()) {
                String word = scanner.next();
                if (word.length() > longest.length()) longest = word;
            }
        }
        System.out.println("Longest word: " + longest);
    }
}
