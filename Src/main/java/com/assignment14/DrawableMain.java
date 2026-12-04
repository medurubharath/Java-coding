package com.assignment14;

interface Drawable { void draw(); }
class DrawingCircle implements Drawable {
    public void draw() { System.out.println("Drawing a Circle"); }
}
class DrawingRectangle implements Drawable {
    public void draw() { System.out.println("Drawing a Rectangle"); }
}
class DrawingTriangle implements Drawable {
    public void draw() { System.out.println("Drawing a Triangle"); }
}
public class DrawableMain {
    public static void main(String[] args) {
        new DrawingCircle().draw();
        new DrawingRectangle().draw();
        new DrawingTriangle().draw();
    }
}
