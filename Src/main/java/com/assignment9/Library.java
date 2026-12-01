package com.assignment9;

import java.util.ArrayList;

public class Library {

    private ArrayList<String> books = new ArrayList<>();

    public void addBook(String book) {
        books.add(book);
    }

    public void removeBook(String book) {
        books.remove(book);
    }

    public void displayBooks() {
        System.out.println("Books: " + books);
    }

    public static void main(String[] args) {

        Library library = new Library();

        library.addBook("Java Programming");
        library.addBook("Python Programming");
        library.addBook("SQL Programming");

        System.out.println("Library Collection:");
        library.displayBooks();

        library.removeBook("Python Programming");

        System.out.println("\nAfter Removing Book:");
        library.displayBooks();
    }
}