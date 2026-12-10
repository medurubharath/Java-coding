package com.assignment20;

import java.util.TreeMap;
import java.util.Comparator;

public class TreeMapComparator {

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<Integer, String>(new Comparator<Integer>() {
            public int compare(Integer a, Integer b) {
                return b.compareTo(a);
            }
        });
        map.put(10, "Red");
        map.put(20, "Green");
        map.put(30, "Blue");
        System.out.println(map);
    }
}
