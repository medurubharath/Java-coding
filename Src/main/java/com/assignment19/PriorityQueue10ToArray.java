package com.assignment19;

import java.util.*;

public class PriorityQueue10ToArray {
    public static void main(String[] args) {
        PriorityQueue<String> s = new PriorityQueue<String>(Arrays.asList("Red", "Green", "Blue"));
        String[] arr = s.toArray(new String[s.size()]);
        System.out.println(Arrays.toString(arr));
    }
}
