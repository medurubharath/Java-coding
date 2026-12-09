package com.assignment17;

import java.util.*;

public class ArrayList14Swap {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        Collections.swap(list, 0, 2);

        System.out.println(list);
    }
}
