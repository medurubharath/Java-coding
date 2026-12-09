package com.assignment17;

import java.util.*;

public class ArrayList20IncreaseCapacity {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        list.ensureCapacity(20);
        System.out.println("Capacity increased to at least 20");

        System.out.println(list);
    }
}
