package com.assignment11;

class ShapeDetails {

    double getArea() {
        return 0;
    }

    double getPerimeter() {
        return 0;
    }
}

class CircleDetails extends ShapeDetails {

    double radius;

    CircleDetails(double radius) {
        this.radius = radius;
    }

    @Override
    double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}

class RectangleDetails extends ShapeDetails {

    double length;
    double width;

    RectangleDetails(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double getArea() {
        return length * width;
    }

    @Override
    double getPerimeter() {
        return 2 * (length + width);
    }
}

class TriangleDetails extends ShapeDetails {

    double a;
    double b;
    double c;

    TriangleDetails(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    double getArea() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    double getPerimeter() {
        return a + b + c;
    }

    public static void main(String[] args) {

        CircleDetails circle = new CircleDetails(5);
        RectangleDetails rectangle = new RectangleDetails(10, 5);
        TriangleDetails triangle = new TriangleDetails(3, 4, 5);

        System.out.println("Circle Area: " + circle.getArea());
        System.out.println("Circle Perimeter: " + circle.getPerimeter());

        System.out.println("Rectangle Area: " + rectangle.getArea());
        System.out.println("Rectangle Perimeter: " + rectangle.getPerimeter());

        System.out.println("Triangle Area: " + triangle.getArea());
        System.out.println("Triangle Perimeter: " + triangle.getPerimeter());
    }
}