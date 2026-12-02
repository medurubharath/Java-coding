package com.assignment11;

class Vehicle {

    int speed = 0;

    void speedUp() {
        speed = speed + 5;
    }
}

class Car extends Vehicle {

    @Override
    void speedUp() {
        speed = speed + 20;
    }
}

class Bicycle extends Vehicle {

    @Override
    void speedUp() {
        speed = speed + 10;
    }

    public static void main(String[] args) {

        Car car = new Car();
        Bicycle bicycle = new Bicycle();

        car.speedUp();
        bicycle.speedUp();

        System.out.println("Car Speed: " + car.speed + " km/h");
        System.out.println("Bicycle Speed: " + bicycle.speed + " km/h");
    }
}