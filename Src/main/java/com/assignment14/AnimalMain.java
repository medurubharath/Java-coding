package com.assignment14;

interface Animal { void bark(); }
class Dog implements Animal {
    public void bark() { System.out.println("Dog is barking"); }
    public void speak() { bark(); }
}
public class AnimalMain {
    public static void main(String[] args) { new Dog().speak(); }
}
