package com.assignment17;

import java.util.*;

public class LinkedList02Iterate {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        for (String color : list) {
            System.out.println(color);
        }

        System.out.println(list);
    }
}
