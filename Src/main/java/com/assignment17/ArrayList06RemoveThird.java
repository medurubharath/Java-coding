package com.assignment17;

import java.util.*;

public class ArrayList06RemoveThird {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        list.remove(2);

        System.out.println(list);
    }
}
