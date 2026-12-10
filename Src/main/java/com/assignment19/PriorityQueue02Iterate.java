package com.assignment19;

import java.util.*;

public class PriorityQueue02Iterate {
    public static void main(String[] args) {
        PriorityQueue<String> s = new PriorityQueue<String>(Arrays.asList("Red", "Green", "Blue"));
        for (String color : s) {
            System.out.println(color);
        }
    }
}
