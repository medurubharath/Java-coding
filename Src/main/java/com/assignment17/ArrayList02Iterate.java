package com.assignment17;

import java.util.*;

public class ArrayList02Iterate {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        for (String color : list) {
            System.out.println(color);
        }

        System.out.println(list);
    }
}
