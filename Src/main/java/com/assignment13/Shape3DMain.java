package com.assignment13;

abstract class Shape3D {

    abstract double calculateVolume();
    abstract double calculateSurfaceArea();
}

class Sphere extends Shape3D {

    double radius;

    Sphere(double radius) {
        this.radius = radius;
    }

    @Override
    double calculateVolume() {
        return 4.0 / 3 * Math.PI * radius * radius * radius;
    }

    @Override
    double calculateSurfaceArea() {
        return 4 * Math.PI * radius * radius;
    }
}

class Cube extends Shape3D {

    double side;

    Cube(double side) {
        this.side = side;
    }

    @Override
    double calculateVolume() {
        return side * side * side;
    }

    @Override
    double calculateSurfaceArea() {
        return 6 * side * side;
    }
}

public class Shape3DMain {

    public static void main(String[] args) {

        Sphere sphere = new Sphere(5);

        System.out.println("Sphere calculateVolume: " + sphere.calculateVolume());
        System.out.println("Sphere calculateSurfaceArea: " + sphere.calculateSurfaceArea());

        Cube cube = new Cube(4);

        System.out.println("Cube calculateVolume: " + cube.calculateVolume());
        System.out.println("Cube calculateSurfaceArea: " + cube.calculateSurfaceArea());
    }
}