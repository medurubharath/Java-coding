package com.assignment16;

import java.io.*;
import java.util.*;
import java.nio.file.*;

public class ByteArrayMain {
    public static void main(String[] args) throws IOException {
        byte[] data = Files.readAllBytes(Paths.get("C:\\Users\\medur\\Downloads\\aaa\\Java-coding\\Src\\main\\java\\com\\assignment16\\sample.txt"));
        System.out.println(Arrays.toString(data));
    }
}
