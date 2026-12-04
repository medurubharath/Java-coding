package com.assignment14;

interface Searchable { boolean search(String keyword); }
class Document implements Searchable {
    private String text = "Java is a programming language";
    public boolean search(String keyword) { return text.contains(keyword); }
}
class WebPage implements Searchable {
    private String content = "Welcome to the Java website";
    public boolean search(String keyword) { return content.contains(keyword); }
}
public class SearchableMain {
    public static void main(String[] args) {
        System.out.println("Document: " + new Document().search("Java"));
        System.out.println("WebPage: " + new WebPage().search("Python"));
    }
}
