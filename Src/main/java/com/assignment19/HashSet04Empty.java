package com.assignment19;

import java.util.*;

public class HashSet04Empty {
    public static void main(String[] args) {
        HashSet<String> s = new HashSet<String>(Arrays.asList("Red", "Green", "Blue"));
        s.clear();
        System.out.println(s);
    }
}
