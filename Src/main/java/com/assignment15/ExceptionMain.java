package com.assignment15;

public class ExceptionMain {

    public static void main(String[] args) {

        try {
            throw new Exception("An exception occurred");
        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        System.out.println("Program continues");
    }
}