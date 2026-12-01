package com.assignment9;

import java.util.ArrayList;

public class Movie {

    private String title;
    private String director;
    private ArrayList<String> actors = new ArrayList<>();
    private ArrayList<String> reviews = new ArrayList<>();

    public Movie(String title, String director) {
        this.title = title;
        this.director = director;
    }

    public void addActor(String actor) {
        actors.add(actor);
    }

    public void addReview(String review) {
        reviews.add(review);
    }

    public ArrayList<String> getReviews() {
        return new ArrayList<>(reviews);
    }

    public void displayMovie() {
        System.out.println("Title: " + title);
        System.out.println("Director: " + director);
        System.out.println("Actors: " + actors);
        System.out.println("Reviews: " + getReviews());
    }

    public static void main(String[] args) {

        Movie movie = new Movie("Baahubali", "S.S. Rajamouli");

        movie.addActor("Prabhas");
        movie.addActor("Rana");
        movie.addActor("Anushka");

        movie.addReview("Excellent movie");
        movie.addReview("Amazing visual effects");
        movie.addReview("Great acting");

        movie.displayMovie();

        System.out.println("\nMovie Reviews:");

        for (String review : movie.getReviews()) {
            System.out.println(review);
        }
    }
}