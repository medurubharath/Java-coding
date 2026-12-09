package com.assignment17;

import java.util.*;

public class ArrayList15Join {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        ArrayList<String> other = new ArrayList<String>();
        other.add("Yellow");
        list.addAll(other);

        System.out.println(list);
    }
}
