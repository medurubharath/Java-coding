package com.assignment19;

import java.util.*;

public class TreeSet05FirstLast {
    public static void main(String[] args) {
        TreeSet<String> s = new TreeSet<String>(Arrays.asList("Red", "Green", "Blue"));
        System.out.println(s.first());
        System.out.println(s.last());
    }
}
