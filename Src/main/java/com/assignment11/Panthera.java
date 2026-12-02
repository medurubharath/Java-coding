package com.assignment11;

class AnimalDetails {

    void move() {
        System.out.println("Animal is moving");
    }

    void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

class BirdDetails extends AnimalDetails {

    @Override
    void move() {
        System.out.println("Bird is flying");
    }

    @Override
    void makeSound() {
        System.out.println("Bird chirps");
    }
}

class Panthera extends AnimalDetails {

    @Override
    void move() {
        System.out.println("Panthera is running");
    }

    @Override
    void makeSound() {
        System.out.println("Panthera roars");
    }

    public static void main(String[] args) {

        BirdDetails bird = new BirdDetails();
        Panthera panthera = new Panthera();

        bird.move();
        bird.makeSound();

        panthera.move();
        panthera.makeSound();
    }
}