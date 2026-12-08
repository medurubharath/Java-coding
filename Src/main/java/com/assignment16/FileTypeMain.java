package com.assignment16;

import java.io.*;

public class FileTypeMain {
    public static void main(String[] args) {
        File file = new File("C:\\Users\\medur\\Downloads\\aaa\\Java-coding\\Src\\main\\java\\com\\assignment16\\sample.txt");
        if (file.isDirectory()) System.out.println("Directory");
        else if (file.isFile()) System.out.println("File");
        else System.out.println("Path does not exist");
    }
}
