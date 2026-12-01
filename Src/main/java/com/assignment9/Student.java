package com.assignment9;

import java.util.ArrayList;

public class Student {

    private String name;
    private String grade;
    private ArrayList<String> courses = new ArrayList<>();

    public Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
    }

    public void addCourse(String course) {
        courses.add(course);
    }

    public void removeCourse(String course) {
        courses.remove(course);
    }

    public void displayStudent() {
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
        System.out.println("Courses: " + courses);
    }

    public static void main(String[] args) {

        Student student = new Student("John", "A");

        student.addCourse("Java");
        student.addCourse("Python");
        student.addCourse("SQL");

        System.out.println("Student Details:");
        student.displayStudent();

        student.removeCourse("Python");

        System.out.println("\nAfter Removing Course:");
        student.displayStudent();
    }
}