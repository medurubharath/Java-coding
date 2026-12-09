package com.assignment17;

import java.util.*;

public class LinkedList26Replace {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        list.set(1, "Yellow");

        System.out.println(list);
    }
}
