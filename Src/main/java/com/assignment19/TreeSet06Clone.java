package com.assignment19;

import java.util.*;

public class TreeSet06Clone {
    public static void main(String[] args) {
        TreeSet<String> s = new TreeSet<String>(Arrays.asList("Red", "Green", "Blue"));
        Object copy = s.clone();
        System.out.println(copy);
    }
}
