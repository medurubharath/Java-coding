package com.assignment16;

import java.io.*;

public class FileExistsMain {
    public static void main(String[] args) {
        File file = new File("sample.txt");
        System.out.println("Exists: " + file.exists());
    }
}
