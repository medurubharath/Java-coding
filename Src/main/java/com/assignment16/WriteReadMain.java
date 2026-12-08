package com.assignment16;

import java.io.*;

public class WriteReadMain {
    public static void main(String[] args) throws IOException {
        try (FileWriter writer = new FileWriter("output.txt")) {
            writer.write("Hello Java\nWelcome to File Handling\n");
        }
        try (BufferedReader reader = new BufferedReader(new FileReader("output.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) System.out.println(line);
        }
    }
}
