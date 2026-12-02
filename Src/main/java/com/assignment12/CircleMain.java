package com.assignment12;

public class CircleMain {

    public static void main(String[] args) {

        Circle circle = new Circle();

        circle.setRadius(5);

        System.out.println("Radius: " + circle.getRadius());
        System.out.println("Area: " + circle.calculateArea());
        System.out.println("Perimeter: " + circle.calculatePerimeter());
    }
}