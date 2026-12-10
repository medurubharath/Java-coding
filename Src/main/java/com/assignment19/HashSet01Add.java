package com.assignment19;

import java.util.*;

public class HashSet01Add {
    public static void main(String[] args) {
        HashSet<String> s = new HashSet<String>(Arrays.asList("Red", "Green", "Blue"));
        s.add("Yellow");
        System.out.println(s);
    }
}
