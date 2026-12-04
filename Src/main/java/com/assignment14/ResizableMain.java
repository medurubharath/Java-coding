package com.assignment14;

interface Resizable {
    void resizeWidth(int width);
    void resizeHeight(int height);
}
class ResizableRectangle implements Resizable {
    private int width = 5;
    private int height = 10;
    public void resizeWidth(int width) { this.width = width; }
    public void resizeHeight(int height) { this.height = height; }
    public void display() { System.out.println("Width: " + width + ", Height: " + height); }
}
public class ResizableMain {
    public static void main(String[] args) {
        ResizableRectangle rectangle = new ResizableRectangle();
        rectangle.display();
        rectangle.resizeWidth(15);
        rectangle.resizeHeight(20);
        rectangle.display();
    }
}
