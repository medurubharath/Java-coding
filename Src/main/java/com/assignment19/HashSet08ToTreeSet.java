package com.assignment19;

import java.util.*;

public class HashSet08ToTreeSet {
    public static void main(String[] args) {
        HashSet<String> s = new HashSet<String>(Arrays.asList("Red", "Green", "Blue"));
        TreeSet<String> result = new TreeSet<String>(s);
        System.out.println(result);
    }
}
