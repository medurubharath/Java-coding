package com.assignment16;

import java.io.*;
import java.util.*;
import java.nio.file.*;
import java.nio.charset.Charset;

public class LinesArrayMain {
    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get("C:\\Users\\medur\\Downloads\\aaa\\Java-coding\\Src\\main\\java\\com\\assignment16\\sample.txt"), Charset.defaultCharset());
        String[] array = lines.toArray(new String[lines.size()]);
        System.out.println(Arrays.toString(array));
    }
}
