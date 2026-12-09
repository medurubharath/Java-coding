package com.assignment17;

import java.util.*;

public class LinkedList21RetrieveLast {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        System.out.println(list.peekLast());

        System.out.println(list);
    }
}
