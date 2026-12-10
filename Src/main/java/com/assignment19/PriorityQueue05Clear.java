package com.assignment19;

import java.util.*;

public class PriorityQueue05Clear {
    public static void main(String[] args) {
        PriorityQueue<String> s = new PriorityQueue<String>(Arrays.asList("Red", "Green", "Blue"));
        s.clear();
        System.out.println(s);
    }
}
