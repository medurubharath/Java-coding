package com.assignment19;

import java.util.*;

public class TreeSet02Iterate {
    public static void main(String[] args) {
        TreeSet<String> s = new TreeSet<String>(Arrays.asList("Red", "Green", "Blue"));
        for (String color : s) {
            System.out.println(color);
        }
    }
}
