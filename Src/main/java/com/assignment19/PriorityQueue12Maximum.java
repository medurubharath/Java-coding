package com.assignment19;

import java.util.*;

public class PriorityQueue12Maximum {
    public static void main(String[] args) {
        PriorityQueue<String> s = new PriorityQueue<String>(Arrays.asList("Red", "Green", "Blue"));
        PriorityQueue<String> max = new PriorityQueue<String>(11, Collections.reverseOrder());
        max.addAll(s);
        while (!max.isEmpty()) {
            System.out.println(max.poll());
        }
    }
}
