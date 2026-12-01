package com.assignment9;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class Restaurant {

    private LinkedHashMap<String, Double> menuItems = new LinkedHashMap<>();
    private ArrayList<Double> ratings = new ArrayList<>();

    public void addItem(String item, double price) {
        menuItems.put(item, price);
    }

    public void removeItem(String item) {
        menuItems.remove(item);
    }

    public void addRating(double rating) {
        ratings.add(rating);
    }

    public double calculateAverageRating() {
        if (ratings.isEmpty()) {
            return 0;
        }

        double total = 0;

        for (double rating : ratings) {
            total = total + rating;
        }

        return total / ratings.size();
    }

    public void displayMenu() {
        for (String item : menuItems.keySet()) {
            System.out.println(item + ": $" + menuItems.get(item));
        }
    }

    public static void main(String[] args) {

        Restaurant restaurant = new Restaurant();

        restaurant.addItem("Pizza", 12.0);
        restaurant.addItem("Burger", 8.0);
        restaurant.addItem("Pasta", 10.0);

        restaurant.addRating(4.0);
        restaurant.addRating(5.0);
        restaurant.addRating(4.5);

        System.out.println("Restaurant Menu:");
        restaurant.displayMenu();

        restaurant.removeItem("Burger");

        System.out.println("\nAfter Removing Item:");
        restaurant.displayMenu();

        System.out.println("\nAverage Rating: " +
                restaurant.calculateAverageRating());
    }
}