package com.assignment17;

import java.util.*;

public class LinkedList03IterateFromPosition {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        ListIterator<String> it = list.listIterator(1);
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        System.out.println(list);
    }
}
