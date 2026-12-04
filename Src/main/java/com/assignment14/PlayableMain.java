package com.assignment14;

interface Playable { void play(); }
class Football implements Playable {
    public void play() { System.out.println("Playing football"); }
}
class Volleyball implements Playable {
    public void play() { System.out.println("Playing volleyball"); }
}
class Basketball implements Playable {
    public void play() { System.out.println("Playing basketball"); }
}
public class PlayableMain {
    public static void main(String[] args) {
        new Football().play();
        new Volleyball().play();
        new Basketball().play();
    }
}
