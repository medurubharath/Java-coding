package com.assignment19;

import java.util.*;

public class TreeSet03AddAll {
    public static void main(String[] args) {
        TreeSet<String> s = new TreeSet<String>(Arrays.asList("Red", "Green", "Blue"));
        TreeSet<String> other = new TreeSet<String>(Arrays.asList("Yellow", "White"));
        s.addAll(other);
        System.out.println(s);
    }
}
