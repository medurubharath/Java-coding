package com.assignment16;

import java.io.*;

public class ExtensionFilesMain {
    public static void main(String[] args) {
        File folder = new File(".");
        File[] files = folder.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isFile() && file.getName().endsWith(".md")) System.out.println(file.getName());
            }
        }
    }
}
