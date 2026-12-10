package com.assignment19;

import java.util.*;

public class TreeSet09LessThanSeven {
    public static void main(String[] args) {
        TreeSet<Integer> s = new TreeSet<Integer>(Arrays.asList(2, 4, 7, 9, 12));
        System.out.println(s.headSet(7));
    }
}
