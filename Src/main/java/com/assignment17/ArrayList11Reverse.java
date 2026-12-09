package com.assignment17;

import java.util.*;

public class ArrayList11Reverse {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        Collections.reverse(list);

        System.out.println(list);
    }
}
