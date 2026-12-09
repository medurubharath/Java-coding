package com.assignment17;

import java.util.*;

public class LinkedList07InsertFront {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        list.offerFirst("Yellow");

        System.out.println(list);
    }
}
