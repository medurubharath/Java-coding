package com.assignment19;

import java.util.*;

public class HashSet10Compare {
    public static void main(String[] args) {
        HashSet<String> s = new HashSet<String>(Arrays.asList("Red", "Green", "Blue"));
        HashSet<String> other = new HashSet<String>(Arrays.asList("Red", "Blue"));
        System.out.println(s.equals(other));
    }
}
