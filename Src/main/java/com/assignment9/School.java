package com.assignment9;

import java.util.ArrayList;

public class School {

    private ArrayList<String> students = new ArrayList<>();
    private ArrayList<String> teachers = new ArrayList<>();
    private ArrayList<String> classes = new ArrayList<>();

    public void addStudent(String student) {
        students.add(student);
    }

    public void removeStudent(String student) {
        students.remove(student);
    }

    public void addTeacher(String teacher) {
        teachers.add(teacher);
    }

    public void removeTeacher(String teacher) {
        teachers.remove(teacher);
    }

    public void createClass(String className) {
        classes.add(className);
    }

    public void displaySchool() {
        System.out.println("Students: " + students);
        System.out.println("Teachers: " + teachers);
        System.out.println("Classes: " + classes);
    }

    public static void main(String[] args) {

        School school = new School();

        school.addStudent("John");
        school.addStudent("David");
        school.addStudent("James");

        school.addTeacher("Robert");
        school.addTeacher("Michael");

        school.createClass("Mathematics");
        school.createClass("Science");
        school.createClass("English");

        System.out.println("School Details:");
        school.displaySchool();

        school.removeStudent("David");
        school.removeTeacher("Michael");

        System.out.println("\nAfter Removing Student and Teacher:");
        school.displaySchool();
    }
}