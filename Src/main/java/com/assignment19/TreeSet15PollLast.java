package com.assignment19;

import java.util.*;

public class TreeSet15PollLast {
    public static void main(String[] args) {
        TreeSet<String> s = new TreeSet<String>(Arrays.asList("Red", "Green", "Blue"));
        System.out.println(s.pollLast());
        System.out.println(s);
    }
}
