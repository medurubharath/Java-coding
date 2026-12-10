package com.assignment19;

import java.util.*;

public class TreeSet16Remove {
    public static void main(String[] args) {
        TreeSet<String> s = new TreeSet<String>(Arrays.asList("Red", "Green", "Blue"));
        s.remove("Red");
        System.out.println(s);
    }
}
