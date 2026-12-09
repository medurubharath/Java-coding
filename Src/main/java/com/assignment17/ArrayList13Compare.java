package com.assignment17;

import java.util.*;

public class ArrayList13Compare {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        ArrayList<String> other = new ArrayList<String>(list);
        System.out.println(list.equals(other));

        System.out.println(list);
    }
}
