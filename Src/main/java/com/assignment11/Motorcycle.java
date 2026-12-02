package com.assignment11;

class EngineVehicle {

    void startEngine() {
        System.out.println("Vehicle engine starts");
    }

    void stopEngine() {
        System.out.println("Vehicle engine stops");
    }
}

class EngineCar extends EngineVehicle {

    @Override
    void startEngine() {
        System.out.println("Car engine starts");
    }

    @Override
    void stopEngine() {
        System.out.println("Car engine stops");
    }
}

class Motorcycle extends EngineVehicle {

    @Override
    void startEngine() {
        System.out.println("Motorcycle engine starts");
    }

    @Override
    void stopEngine() {
        System.out.println("Motorcycle engine stops");
    }

    public static void main(String[] args) {

        EngineCar car = new EngineCar();
        Motorcycle motorcycle = new Motorcycle();

        car.startEngine();
        car.stopEngine();

        motorcycle.startEngine();
        motorcycle.stopEngine();
    }
}