package com.assignment13;

abstract class Shape {

    abstract double calculateArea();
    abstract double calculatePerimeter();
}

class Circle2D extends Shape {

    double radius;

    Circle2D(double radius) {
        this.radius = radius;
    }

    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }
}

class Triangle2D extends Shape {

    double a;
    double b;
    double c;

    Triangle2D(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    double calculateArea() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    double calculatePerimeter() {
        return a + b + c;
    }
}

public class ShapeMain {

    public static void main(String[] args) {

        Circle2D circle = new Circle2D(5);

        System.out.println("Circle calculateArea: " + circle.calculateArea());
        System.out.println("Circle calculatePerimeter: " + circle.calculatePerimeter());

        Triangle2D triangle = new Triangle2D(3, 4, 5);

        System.out.println("Triangle calculateArea: " + triangle.calculateArea());
        System.out.println("Triangle calculatePerimeter: " + triangle.calculatePerimeter());
    }
} 