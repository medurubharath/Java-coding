package com.assignment20;

import java.util.HashMap;

public class HashMapCopy {

    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<Integer, String>();
        map.put(1, "Red");
        map.put(2, "Green");
        map.put(3, "Blue");
        HashMap<Integer, String> copy = new HashMap<Integer, String>();
        copy.putAll(map);
        System.out.println(copy);
    }
}
