package com.assignment16;

import java.io.*;

public class FilePermissionMain {
    public static void main(String[] args) {
        File file = new File("C:\\Users\\medur\\Downloads\\aaa\\Java-coding\\Src\\main\\java\\com\\assignment16\\sample.txt");
        System.out.println("Readable: " + file.canRead());
        System.out.println("Writable: " + file.canWrite());
    }
}
