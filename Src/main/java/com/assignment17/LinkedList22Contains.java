package com.assignment17;

import java.util.*;

public class LinkedList22Contains {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        System.out.println(list.contains("Green"));

        System.out.println(list);
    }
}
