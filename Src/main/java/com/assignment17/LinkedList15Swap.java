package com.assignment17;

import java.util.*;

public class LinkedList15Swap {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        Collections.swap(list, 0, 2);

        System.out.println(list);
    }
}
