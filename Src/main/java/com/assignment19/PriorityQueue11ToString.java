package com.assignment19;

import java.util.*;

public class PriorityQueue11ToString {
    public static void main(String[] args) {
        PriorityQueue<String> s = new PriorityQueue<String>(Arrays.asList("Red", "Green", "Blue"));
        String text = s.toString();
        System.out.println(text);
    }
}
