package com.assignment17;

import java.util.*;

public class LinkedList05InsertPosition {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        list.add(1, "Yellow");

        System.out.println(list);
    }
}
