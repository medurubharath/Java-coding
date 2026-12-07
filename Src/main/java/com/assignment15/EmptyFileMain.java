package com.assignment15;

import java.io.File;
import java.util.Scanner;

public class EmptyFileMain {

    public static void checkFile(String fileName) throws Exception {

        File file = new File(fileName);
        Scanner scanner = new Scanner(file);

        if (file.length() == 0) {
            throw new Exception("File is empty");
        }

        while (scanner.hasNextLine()) {
            System.out.println(scanner.nextLine());
        }
    }

    public static void main(String[] args) {

        try {
            checkFile("file1.txt");
        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}