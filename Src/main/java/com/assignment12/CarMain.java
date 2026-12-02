package com.assignment12;

public class CarMain {

    public static void main(String[] args) {

        Car car = new Car(30.5);

        car.setCompanyName("Toyota");
        car.setModelName("Camry");
        car.setYear(2025);

        System.out.println("Company Name: " + car.getCompanyName());
        System.out.println("Model Name: " + car.getModelName());
        System.out.println("Year: " + car.getYear());
        System.out.println("Mileage: " + car.getMileage());
    }
}