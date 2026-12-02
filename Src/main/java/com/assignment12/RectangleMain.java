package com.assignment12;

public class RectangleMain {

    public static void main(String[] args) {

        Rectangle rectangle = new Rectangle();

        rectangle.setLength(10);
        rectangle.setWidth(5);

        System.out.println("Length: " + rectangle.getLength());
        System.out.println("Width: " + rectangle.getWidth());
    }
}