package com.assignment17;

import java.util.*;

public class LinkedList04ReverseIteration {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        Iterator<String> it = list.descendingIterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        System.out.println(list);
    }
}
