package com.assignment17;

import java.util.*;

public class LinkedList12RemoveElement {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        list.remove("Green");

        System.out.println(list);
    }
}
