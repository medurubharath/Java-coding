package com.assignment19;

import java.util.*;

public class HashSet07ToArray {
    public static void main(String[] args) {
        HashSet<String> s = new HashSet<String>(Arrays.asList("Red", "Green", "Blue"));
        String[] arr = s.toArray(new String[s.size()]);
        System.out.println(Arrays.toString(arr));
    }
}
