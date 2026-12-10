package com.assignment19;

import java.util.*;

public class TreeSet14PollFirst {
    public static void main(String[] args) {
        TreeSet<String> s = new TreeSet<String>(Arrays.asList("Red", "Green", "Blue"));
        System.out.println(s.pollFirst());
        System.out.println(s);
    }
}
