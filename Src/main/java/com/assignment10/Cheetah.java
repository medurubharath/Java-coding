package com.assignment10;

class Animal {

    void move() {
        System.out.println("Animal is moving");
    }
}

class Cheetah extends Animal {

    @Override
    void move() {
        System.out.println("Cheetah is running");
    }

    public static void main(String[] args) {

        Cheetah cheetah = new Cheetah();

        cheetah.move();
    }
}