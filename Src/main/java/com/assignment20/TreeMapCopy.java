package com.assignment20;

import java.util.TreeMap;

public class TreeMapCopy {

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<Integer, String>();
        map.put(10, "Red");
        map.put(20, "Green");
        map.put(30, "Blue");
        TreeMap<Integer, String> copy = new TreeMap<Integer, String>();
        copy.putAll(map);
        System.out.println(copy);
    }
}
