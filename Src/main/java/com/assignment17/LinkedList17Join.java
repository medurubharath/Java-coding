package com.assignment17;

import java.util.*;

public class LinkedList17Join {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        LinkedList<String> other = new LinkedList<String>();
        other.add("Yellow");
        list.addAll(other);

        System.out.println(list);
    }
}
