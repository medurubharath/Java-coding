package com.assignment9;

import java.util.ArrayList;
import java.util.Random;

public class MusicLibrary {

    private ArrayList<String> songs = new ArrayList<>();

    public void addSong(String song) {
        songs.add(song);
    }

    public void removeSong(String song) {
        songs.remove(song);
    }

    public void playRandomSong() {
        if (songs.isEmpty()) {
            System.out.println("No songs available");
        } else {
            Random random = new Random();
            int index = random.nextInt(songs.size());
            System.out.println("Playing: " + songs.get(index));
        }
    }

    public void displaySongs() {
        System.out.println("Songs: " + songs);
    }

    public static void main(String[] args) {

        MusicLibrary library = new MusicLibrary();

        library.addSong("Perfect");
        library.addSong("Believer");
        library.addSong("Shape of You");

        System.out.println("Music Library:");
        library.displaySongs();

        library.removeSong("Believer");

        System.out.println("\nAfter Removing Song:");
        library.displaySongs();

        System.out.println("\nRandom Song:");
        library.playRandomSong();
    }
}