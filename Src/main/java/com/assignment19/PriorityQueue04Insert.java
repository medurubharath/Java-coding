package com.assignment19;

import java.util.*;

public class PriorityQueue04Insert {
    public static void main(String[] args) {
        PriorityQueue<String> s = new PriorityQueue<String>(Arrays.asList("Red", "Green", "Blue"));
        s.offer("Yellow");
        System.out.println(s);
    }
}
