package com.assignment19;

import java.util.*;

public class TreeSet08Compare {
    public static void main(String[] args) {
        TreeSet<String> s = new TreeSet<String>(Arrays.asList("Red", "Green", "Blue"));
        TreeSet<String> other = new TreeSet<String>(Arrays.asList("Red", "Blue"));
        System.out.println(s.equals(other));
    }
}
