package com.assignment20;

import java.util.TreeMap;

public class TreeMapExclusiveTailMap {

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<Integer, String>();
        map.put(10, "Red");
        map.put(20, "Green");
        map.put(30, "Blue");
        System.out.println(map.tailMap(20, false));
    }
}
