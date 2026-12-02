package com.assignment11;

class WildAnimal {

    void eat() {
        System.out.println("Animal eats food");
    }

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Lion extends WildAnimal {

    @Override
    void eat() {
        System.out.println("Lion eats meat");
    }

    @Override
    void sound() {
        System.out.println("Lion roars");
    }
}

class Tiger extends WildAnimal {

    @Override
    void eat() {
        System.out.println("Tiger eats meat");
    }

    @Override
    void sound() {
        System.out.println("Tiger growls");
    }
}

class Panther2 extends WildAnimal {

    @Override
    void eat() {
        System.out.println("Panther eats meat");
    }

    @Override
    void sound() {
        System.out.println("Panther growls");
    }

    public static void main(String[] args) {

        Lion lion = new Lion();
        Tiger tiger = new Tiger();
        Panther2 panther = new Panther2();

        lion.eat();
        lion.sound();

        tiger.eat();
        tiger.sound();

        panther.eat();
        panther.sound();
    }
}