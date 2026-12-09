package com.assignment17;

import java.util.*;

public class LinkedList24Compare {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        LinkedList<String> other = new LinkedList<String>(list);
        System.out.println(list.equals(other));

        System.out.println(list);
    }
}
