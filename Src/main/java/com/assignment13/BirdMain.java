package com.assignment13;

abstract class Bird {
    abstract void fly();
    abstract void makeSound();
}

class Eagle extends Bird {
    @Override
    void fly() {
        System.out.println("Eagle soars high");
    }

    @Override
    void makeSound() {
        System.out.println("Eagle makes a high-pitched call");
    }
}

class Hawk extends Bird {
    @Override
    void fly() {
        System.out.println("Hawk glides through the air");
    }

    @Override
    void makeSound() {
        System.out.println("Hawk screeches");
    }
}

public class BirdMain {
    public static void main(String[] args) {
        Eagle eagle = new Eagle();
        eagle.fly();
        eagle.makeSound();

        Hawk hawk = new Hawk();
        hawk.fly();
        hawk.makeSound();
    }
}
