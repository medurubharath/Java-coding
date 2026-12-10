package com.assignment19;

import java.util.*;

public class PriorityQueue08Peek {
    public static void main(String[] args) {
        PriorityQueue<String> s = new PriorityQueue<String>(Arrays.asList("Red", "Green", "Blue"));
        System.out.println(s.peek());
    }
}
