package com.assignment17;

import java.util.*;

public class LinkedList16Shuffle {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        Collections.shuffle(list);

        System.out.println(list);
    }
}
