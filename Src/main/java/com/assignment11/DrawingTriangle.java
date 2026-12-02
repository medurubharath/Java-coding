package com.assignment11;

class DrawingShape {

    void draw() {
        System.out.println("Drawing a shape");
    }

    double calculateArea() {
        return 0;
    }
}

class DrawingCircle extends DrawingShape {

    double radius;

    DrawingCircle(double radius) {
        this.radius = radius;
    }

    @Override
    void draw() {
        System.out.println("Drawing a Circle");
    }

    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Square extends DrawingShape {

    double side;

    Square(double side) {
        this.side = side;
    }

    @Override
    void draw() {
        System.out.println("Drawing a Square");
    }

    @Override
    double calculateArea() {
        return side * side;
    }
}

class DrawingTriangle extends DrawingShape {

    double base;
    double height;

    DrawingTriangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    void draw() {
        System.out.println("Drawing a Triangle");
    }

    @Override
    double calculateArea() {
        return 0.5 * base * height;
    }

    public static void main(String[] args) {

        DrawingCircle circle = new DrawingCircle(5);
        Square square = new Square(4);
        DrawingTriangle triangle = new DrawingTriangle(6, 4);

        circle.draw();
        System.out.println("Area: " + circle.calculateArea());

        square.draw();
        System.out.println("Area: " + square.calculateArea());

        triangle.draw();
        System.out.println("Area: " + triangle.calculateArea());
    }
}