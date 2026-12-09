package com.assignment17;

import java.util.*;

public class LinkedList10Occurrences {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        list.add("Red");
        System.out.println("First: " + list.indexOf("Red"));
        System.out.println("Last: " + list.lastIndexOf("Red"));

        System.out.println(list);
    }
}
