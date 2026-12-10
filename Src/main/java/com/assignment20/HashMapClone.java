package com.assignment20;

import java.util.HashMap;

public class HashMapClone {

    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<Integer, String>();
        map.put(1, "Red");
        map.put(2, "Green");
        map.put(3, "Blue");
        Object copy = map.clone();
        System.out.println(copy);
    }
}
