package com.assignment16;

import java.io.*;

public class ReadLinesMain {
    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader("C:\\Users\\medur\\Downloads\\aaa\\Java-coding\\Src\\main\\java\\com\\assignment16\\sample.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) System.out.println(line);
        }
    }
}
