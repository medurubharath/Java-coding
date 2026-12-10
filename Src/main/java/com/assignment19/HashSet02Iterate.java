package com.assignment19;

import java.util.*;

public class HashSet02Iterate {
    public static void main(String[] args) {
        HashSet<String> s = new HashSet<String>(Arrays.asList("Red", "Green", "Blue"));
        for (String color : s) {
            System.out.println(color);
        }
    }
}
