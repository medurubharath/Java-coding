package com.assignment16;

import java.io.*;

public class ReadTextMain {
    public static void main(String[] args) throws IOException {
        try (FileReader reader = new FileReader("C:\\Users\\medur\\Downloads\\aaa\\Java-coding\\Src\\main\\java\\com\\assignment16\\sample.txt")) {
            int ch;
            while ((ch = reader.read()) != -1) System.out.print((char) ch);
        }
    }
}
