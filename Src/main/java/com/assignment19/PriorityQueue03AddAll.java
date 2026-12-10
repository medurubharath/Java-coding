package com.assignment19;

import java.util.*;

public class PriorityQueue03AddAll {
    public static void main(String[] args) {
        PriorityQueue<String> s = new PriorityQueue<String>(Arrays.asList("Red", "Green", "Blue"));
        PriorityQueue<String> other = new PriorityQueue<String>(Arrays.asList("Yellow", "White"));
        s.addAll(other);
        System.out.println(s);
    }
}
