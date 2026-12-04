package com.assignment13;

abstract class Person {
    abstract void eat();
    abstract void exercise();
}

class Athlete extends Person {
    @Override
    void eat() {
        System.out.println("Athlete eats healthy food");
    }

    @Override
    void exercise() {
        System.out.println("Athlete exercises daily");
    }
}

class LazyPerson extends Person {
    @Override
    void eat() {
        System.out.println("Lazy person eats snacks");
    }

    @Override
    void exercise() {
        System.out.println("Lazy person rarely exercises");
    }
}

public class PersonMain {
    public static void main(String[] args) {
        Athlete athlete = new Athlete();
        athlete.eat();
        athlete.exercise();

        LazyPerson lazyPerson = new LazyPerson();
        lazyPerson.eat();
        lazyPerson.exercise();
    }
}
