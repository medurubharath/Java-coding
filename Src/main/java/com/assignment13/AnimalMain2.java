package com.assignment13;

abstract class Animal2 {

    abstract void eat();
    abstract void sleep();
}

class Lion2 extends Animal2 {

    @Override
    void eat() {
        System.out.println("Lion eats meat");
    }

    @Override
    void sleep() {
        System.out.println("Lion sleeps in the shade");
    }
}

class Tiger2 extends Animal2 {

    @Override
    void eat() {
        System.out.println("Tiger hunts for food");
    }

    @Override
    void sleep() {
        System.out.println("Tiger sleeps in the forest");
    }
}

class Deer extends Animal2 {

    @Override
    void eat() {
        System.out.println("Deer eats grass");
    }

    @Override
    void sleep() {
        System.out.println("Deer sleeps in a sheltered place");
    }
}

public class AnimalMain2 {

    public static void main(String[] args) {

        Lion2 lion = new Lion2();
        lion.eat();
        lion.sleep();

        Tiger2 tiger = new Tiger2();
        tiger.eat();
        tiger.sleep();

        Deer deer = new Deer();
        deer.eat();
        deer.sleep();
    }
}