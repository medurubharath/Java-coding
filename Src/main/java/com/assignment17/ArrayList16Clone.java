package com.assignment17;

import java.util.*;

public class ArrayList16Clone {

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        ArrayList<String> other = (ArrayList<String>) list.clone();
        System.out.println(other);

        System.out.println(list);
    }
}
