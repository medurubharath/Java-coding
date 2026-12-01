package com.assignment9;
import java.util.ArrayList;

public class Book {

    private String title;
    private String author;
    private String isbn;

    private static ArrayList<Book> bookCollection = new ArrayList<>();

    // Constructor
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    public static void addBook(Book book) {
        bookCollection.add(book);
    }

    public static void removeBook(Book book) {
        bookCollection.remove(book);
    }

    public static void displayBooks() {
        for (Book book : bookCollection) {
            System.out.println("Title: " + book.title);
            System.out.println("Author: " + book.author);
            System.out.println("ISBN: " + book.isbn);
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Book book1 = new Book("Java Programming", "James", "101");
        Book book2 = new Book("Python Programming", "John", "102");
        Book book3 = new Book("SQL Programming", "David", "103");

        addBook(book1);
        addBook(book2);
        addBook(book3);

        System.out.println("Book Collection:");
        displayBooks();

        removeBook(book2);

        System.out.println("After Removing Book:");
        displayBooks();
    }
}