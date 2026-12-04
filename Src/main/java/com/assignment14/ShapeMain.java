package com.assignment14;

interface Shape { double getArea(); }
class Rectangle implements Shape {
    public double getArea() { return 10 * 5; }
}
class Circle implements Shape {
    public double getArea() { return Math.PI * 5 * 5; }
}
class Triangle implements Shape {
    public double getArea() { return 0.5 * 6 * 4; }
}
public class ShapeMain {
    public static void main(String[] args) {
        System.out.println(new Rectangle().getArea());
        System.out.println(new Circle().getArea());
        System.out.println(new Triangle().getArea());
    }
}
