package com.assignment16;

import java.io.*;

public class AppendTextMain {
    public static void main(String[] args) throws IOException {
        File file = new File("C:\\Users\\medur\\Downloads\\aaa\\Java-coding\\Src\\main\\java\\com\\assignment16\\append.txt");
        if (file.isFile()) {
            try (FileWriter writer = new FileWriter(file, true)) {
                writer.write("New line added\n");
            }
            System.out.println("Text appended successfully");
        } else System.out.println("File not found");
    }
}
