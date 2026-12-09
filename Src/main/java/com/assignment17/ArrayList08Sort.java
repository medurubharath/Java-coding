package com.assignment17;

import java.util.*;

public class ArrayList08Sort {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        Collections.sort(list);

        System.out.println(list);
    }
}
