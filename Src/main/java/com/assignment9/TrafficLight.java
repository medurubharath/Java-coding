package com.assignment9;

public class TrafficLight {

    private String color;
    private int duration;

    public TrafficLight(String color, int duration) {
        this.color = color;
        this.duration = duration;
    }

    public void changeColor(String color) {
        this.color = color;
    }

    public boolean isRed() {
        return color.equalsIgnoreCase("Red");
    }

    public boolean isGreen() {
        return color.equalsIgnoreCase("Green");
    }

    public void displayTrafficLight() {
        System.out.println("Color: " + color);
        System.out.println("Duration: " + duration + " seconds");
    }

    public static void main(String[] args) {

        TrafficLight light = new TrafficLight("Red", 30);

        light.displayTrafficLight();

        System.out.println("Is Red: " + light.isRed());
        System.out.println("Is Green: " + light.isGreen());

        light.changeColor("Green");

        System.out.println("\nAfter Changing Color:");

        light.displayTrafficLight();

        System.out.println("Is Red: " + light.isRed());
        System.out.println("Is Green: " + light.isGreen());
    }
}