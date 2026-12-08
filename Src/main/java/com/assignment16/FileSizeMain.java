package com.assignment16;

import java.io.*;

public class FileSizeMain {
    public static void main(String[] args) {
        File file = new File("C:\\Users\\medur\\Downloads\\aaa\\Java-coding\\Src\\main\\java\\com\\assignment16\\sample.txt");
        if (file.isFile()) {
            long bytes = file.length();
            System.out.println("Bytes: " + bytes);
            System.out.println("KB: " + bytes / 1024.0);
            System.out.println("MB: " + bytes / (1024.0 * 1024));
        } else System.out.println("File not found");
    }
}
