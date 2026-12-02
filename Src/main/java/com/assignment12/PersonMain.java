package com.assignment12;

public class PersonMain {

    public static void main(String[] args) {

        Person person = new Person();

        person.setName("Ravi");
        person.setAge(25);
        person.setCountry("India");

        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());
        System.out.println("Country: " + person.getCountry());
    }
}