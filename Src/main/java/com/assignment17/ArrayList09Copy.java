package com.assignment17;

import java.util.*;

public class ArrayList09Copy {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        ArrayList<String> other = new ArrayList<String>(list);
        System.out.println(other);

        System.out.println(list);
    }
}
