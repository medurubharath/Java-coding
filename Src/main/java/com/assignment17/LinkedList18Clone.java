package com.assignment17;

import java.util.*;

public class LinkedList18Clone {

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        LinkedList<String> other = (LinkedList<String>) list.clone();
        System.out.println(other);

        System.out.println(list);
    }
}
