package com.assignment17;

import java.util.*;

public class ArrayList19TrimCapacity {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        list.trimToSize();

        System.out.println(list);
    }
}
