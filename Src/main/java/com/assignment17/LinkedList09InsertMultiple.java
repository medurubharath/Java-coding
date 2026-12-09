package com.assignment17;

import java.util.*;

public class LinkedList09InsertMultiple {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        LinkedList<String> other = new LinkedList<String>();
        other.add("Yellow");
        other.add("White");
        list.addAll(1, other);

        System.out.println(list);
    }
}
