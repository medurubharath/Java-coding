package com.assignment16;

import java.io.*;

public class FirstThreeLinesMain {
    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader("C:\\Users\\medur\\Downloads\\aaa\\Java-coding\\Src\\main\\java\\com\\assignment16\\sample.txt"))) {
            for (int i = 0; i < 3; i++) {
                String line = reader.readLine();
                if (line == null) break;
                System.out.println(line);
            }
        }
    }
}
