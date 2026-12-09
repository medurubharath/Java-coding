package com.assignment17;

import java.util.*;

public class LinkedList23ConvertToArrayList {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        ArrayList<String> other = new ArrayList<String>(list);
        System.out.println(other);

        System.out.println(list);
    }
}
