package com.assignment19;

import java.util.*;

public class HashSet12RemoveAll {
    public static void main(String[] args) {
        HashSet<String> s = new HashSet<String>(Arrays.asList("Red", "Green", "Blue"));
        s.removeAll(new HashSet<String>(s));
        System.out.println(s);
    }
}
