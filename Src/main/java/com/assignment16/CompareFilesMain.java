package com.assignment16;

import java.io.*;

public class CompareFilesMain {
    public static void main(String[] args) {
        File first = new File("sample.txt");
        File second = new File("second.txt");
        int result = first.compareTo(second);
        if (result < 0) System.out.println("First pathname comes before second");
        else if (result > 0) System.out.println("First pathname comes after second");
        else System.out.println("Pathnames are equal");
    }
}
