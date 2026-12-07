package com.assignment15;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileReadMain {

    public static void readFile(String fileName) throws FileNotFoundException {

        File file = new File(fileName);
        Scanner scanner = new Scanner(file);

        while (scanner.hasNextLine()) {
            System.out.println(scanner.nextLine());
        }
    }

    public static void main(String[] args) {

        try {
            readFile("sample.txt");
        } catch (FileNotFoundException e) {
            System.out.println("Exception caught: File not found");
        }
    }
}