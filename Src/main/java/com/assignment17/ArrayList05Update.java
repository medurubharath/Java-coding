package com.assignment17;

import java.util.*;

public class ArrayList05Update {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("Red");
        list.add("Green");
        list.add("Blue");

        list.set(0, "Yellow");

        System.out.println(list);
    }
}
