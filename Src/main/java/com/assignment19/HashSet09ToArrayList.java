package com.assignment19;

import java.util.*;

public class HashSet09ToArrayList {
    public static void main(String[] args) {
        HashSet<String> s = new HashSet<String>(Arrays.asList("Red", "Green", "Blue"));
        ArrayList<String> result = new ArrayList<String>(s);
        System.out.println(result);
    }
}
