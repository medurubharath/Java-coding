package com.assignment17;

import java.util.*;

public class LinkedList06InsertFirstLast {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        list.addFirst("Yellow");
        list.addLast("White");

        System.out.println(list);
    }
}
