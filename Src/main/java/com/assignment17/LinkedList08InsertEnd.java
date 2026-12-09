package com.assignment17;

import java.util.*;

public class LinkedList08InsertEnd {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        list.offerLast("Yellow");

        System.out.println(list);
    }
}
