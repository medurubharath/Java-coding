package com.assignment5;

public class CompareObjects {

    public static void main(String[] args) {

        String obj1 = new String("Java");
        String obj2 = new String("Java");

        System.out.println("Using == operator: " + (obj1 == obj2));

        System.out.println("Using equals() method: " + obj1.equals(obj2));
    }
}