package com.assignment15;

public class OddNumberMain {

    public static void checkNumber(int number) throws Exception {

        if (number % 2 != 0) {
            throw new Exception("Number is odd");
        } else {
            System.out.println("Number is even");
        }
    }

    public static void main(String[] args) {

        try {
            checkNumber(7);
        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}