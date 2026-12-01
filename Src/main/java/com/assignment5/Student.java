package com.assignment5;
public class Student {

    String name = "John";
    int age = 25;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        Student obj = new Student();

        obj.display();
    }
}