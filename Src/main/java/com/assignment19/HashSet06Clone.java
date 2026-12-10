package com.assignment19;

import java.util.*;

public class HashSet06Clone {
    public static void main(String[] args) {
        HashSet<String> s = new HashSet<String>(Arrays.asList("Red", "Green", "Blue"));
        Object copy = s.clone();
        System.out.println(copy);
    }
}
