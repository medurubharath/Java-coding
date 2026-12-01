package com.assignment9;

/**
Write a Java program to create a class called "Person" with a name and age attribute. 
Create two instances of the "Person" class, set their attributes using the constructor, and 
print their name and age. 
**/
public class Person {
    private String name;
    private int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public static void main(String[] args) {
        // Create two instances of Person
        Person person1 = new Person("Alice", 30);
        Person person2 = new Person("Bob", 25);
        System.out.println("Person 1: Name = " + person1.name + ", Age = " + person1.age);
        System.out.println("Person 2: Name = " + person2.name + ", Age = " + person2.age);
    }
}
