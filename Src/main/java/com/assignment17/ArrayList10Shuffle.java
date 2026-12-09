package com.assignment17;

import java.util.*;

public class ArrayList10Shuffle {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        Collections.shuffle(list);

        System.out.println(list);
    }
}
