package com.assignment17;

import java.util.*;

public class ArrayList21ReplaceSecond {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        list.set(1, "Yellow");

        System.out.println(list);
    }
}
