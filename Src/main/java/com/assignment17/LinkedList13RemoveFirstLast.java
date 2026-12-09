package com.assignment17;

import java.util.*;

public class LinkedList13RemoveFirstLast {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        list.removeFirst();
        list.removeLast();

        System.out.println(list);
    }
}
