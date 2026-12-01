package com.assignment9;

import java.util.HashMap;

public class Inventory {

    private HashMap<String, Integer> products = new HashMap<>();

    public void addProduct(String product, int quantity) {
        products.put(product, quantity);
    }

    public void removeProduct(String product) {
        products.remove(product);
    }

    public void checkLowInventory() {
        for (String product : products.keySet()) {
            if (products.get(product) < 10) {
                System.out.println(product + ": " +
                        products.get(product) + " - Low Stock");
            }
        }
    }

    public void displayProducts() {
        System.out.println("Products: " + products);
    }

    public static void main(String[] args) {

        Inventory inventory = new Inventory();

        inventory.addProduct("Laptop", 20);
        inventory.addProduct("Mouse", 5);
        inventory.addProduct("Keyboard", 8);

        System.out.println("Inventory Details:");
        inventory.displayProducts();

        System.out.println("\nLow Inventory:");
        inventory.checkLowInventory();

        inventory.removeProduct("Mouse");

        System.out.println("\nAfter Removing Product:");
        inventory.displayProducts();
    }
}