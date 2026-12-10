package com.assignment19;

import java.util.*;

public class PriorityQueue07Compare {
    public static void main(String[] args) {
        PriorityQueue<String> s = new PriorityQueue<String>(Arrays.asList("Red", "Green", "Blue"));
        PriorityQueue<String> other = new PriorityQueue<String>(Arrays.asList("Red", "Blue"));
        for (String color : s) {
            System.out.println(color + ": " + other.contains(color));
        }
    }
}
