package com.assignment11;

class SurfaceShape {

    void draw() {
        System.out.println("Drawing a shape");
    }

    double calculateArea() {
        return 0;
    }
}

class SurfaceCircle extends SurfaceShape {

    double radius;

    SurfaceCircle(double radius) {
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

class Cylinder extends SurfaceShape {

    double radius;
    double height;

    Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    @Override
    void draw() {
        System.out.println("Drawing a Cylinder");
    }

    @Override
    double calculateArea() {
        return 2 * Math.PI * radius * (radius + height);
    }

    public static void main(String[] args) {

        SurfaceCircle circle = new SurfaceCircle(5);
        Cylinder cylinder = new Cylinder(5, 10);

        circle.draw();
        System.out.println("Circle Area: " + circle.calculateArea());

        cylinder.draw();
        System.out.println("Cylinder Surface Area: " + cylinder.calculateArea());
    }
}