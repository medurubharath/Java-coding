package com.assignment16;

import java.io.*;

public class ListFilesMain {
    public static void main(String[] args) {
        File folder = new File(".");
        String[] names = folder.list();
        if (names != null) {
            for (String name : names) System.out.println(name);
        }
    }
}
