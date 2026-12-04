package com.assignment13;

abstract class Shape2D {
    abstract void draw();
    abstract void resize(double factor);
}

class Rectangle extends Shape2D {
    double length = 10;
    double width = 5;

    @Override
    void draw() {
        System.out.println("Drawing a Rectangle");
        System.out.println("length: " + length);
        System.out.println("width: " + width);
    }

    @Override
    void resize(double factor) {
        if (factor > 0) {
            length = length * factor;
            width = width * factor;
        }
    }
}

class Circle extends Shape2D {
    double radius = 5;

    @Override
    void draw() {
        System.out.println("Drawing a Circle");
        System.out.println("radius: " + radius);
    }

    @Override
    void resize(double factor) {
        if (factor > 0) {
            radius = radius * factor;
        }
    }
}

public class Shape2DMain {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle();
        Circle circle = new Circle();
        rectangle.draw();
        rectangle.resize(2);
        rectangle.draw();
        circle.draw();
        circle.resize(2);
        circle.draw();
    }
}
