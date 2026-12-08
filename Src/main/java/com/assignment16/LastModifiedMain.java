package com.assignment16;

import java.io.*;
import java.util.*;

public class LastModifiedMain {
    public static void main(String[] args) {
        File file = new File("C:\\Users\\medur\\Downloads\\aaa\\Java-coding\\Src\\main\\java\\com\\assignment16\\sample.txt");
        if (file.exists()) System.out.println(new Date(file.lastModified()));
        else System.out.println("File not found");
    }
}
