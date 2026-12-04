package com.assignment14;

interface Flyable { void fly_obj(); }
class Spacecraft implements Flyable {
    public void fly_obj() { System.out.println("Spacecraft flies in space"); }
}
class Airplane implements Flyable {
    public void fly_obj() { System.out.println("Airplane flies in the sky"); }
}
class Helicopter implements Flyable {
    public void fly_obj() { System.out.println("Helicopter flies using rotors"); }
}
public class FlyableMain {
    public static void main(String[] args) {
        new Spacecraft().fly_obj();
        new Airplane().fly_obj();
        new Helicopter().fly_obj();
    }
}
