package com.assignment17;

import java.util.*;

public class ArrayList03InsertFirst {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        list.add(0, "Yellow");

        System.out.println(list);
    }
}
