package com.assignment11;

class Animal {

    void Sound() {
        System.out.println("Animal makes a sound");
    }
}

class Bird extends Animal {

    @Override
    void Sound() {
        System.out.println("Bird chirps");
    }
}

class Cat extends Animal {

    @Override
    void Sound() {
        System.out.println("Cat meows");
    }

    public static void main(String[] args) {

        Bird bird = new Bird();
        Cat cat = new Cat();

        bird.Sound();
        cat.Sound();
    }
}