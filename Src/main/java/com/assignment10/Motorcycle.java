package com.assignment10;

class VehicleDetails {

    String make;
    String model;
    int year;
    String fuelType;

    VehicleDetails(String make, String model, int year, String fuelType) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.fuelType = fuelType;
    }

    double calculateFuelEfficiency() {
        return 0;
    }

    double calculateDistance(double fuel) {
        return fuel * calculateFuelEfficiency();
    }

    double getMaxSpeed() {
        return 0;
    }

    void display() {
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Fuel Efficiency: " + calculateFuelEfficiency() + " km/l");
        System.out.println("Distance: " + calculateDistance(10) + " km");
        System.out.println("Maximum Speed: " + getMaxSpeed() + " km/h");
    }
}

class Truck extends VehicleDetails {

    Truck(String make, String model, int year, String fuelType) {
        super(make, model, year, fuelType);
    }

    @Override
    double calculateFuelEfficiency() {
        return 8;
    }

    @Override
    double getMaxSpeed() {
        return 120;
    }
}

class CarDetails extends VehicleDetails {

    CarDetails(String make, String model, int year, String fuelType) {
        super(make, model, year, fuelType);
    }

    @Override
    double calculateFuelEfficiency() {
        return 15;
    }

    @Override
    double getMaxSpeed() {
        return 180;
    }
}

class Motorcycle extends VehicleDetails {

    Motorcycle(String make, String model, int year, String fuelType) {
        super(make, model, year, fuelType);
    }

    @Override
    double calculateFuelEfficiency() {
        return 35;
    }

    @Override
    double getMaxSpeed() {
        return 150;
    }

    public static void main(String[] args) {

        Truck truck = new Truck("Ford", "F150", 2024, "Diesel");
        CarDetails car = new CarDetails("Toyota", "Camry", 2024, "Petrol");
        Motorcycle bike = new Motorcycle("Honda", "CBR", 2024, "Petrol");

        truck.display();

        System.out.println();

        car.display();

        System.out.println();

        bike.display();
    }
}