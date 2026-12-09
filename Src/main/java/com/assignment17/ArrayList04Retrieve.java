package com.assignment17;

import java.util.*;

public class ArrayList04Retrieve {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        System.out.println(list.get(1));

        System.out.println(list);
    }
}
