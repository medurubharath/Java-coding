package com.assignment12;

import java.util.ArrayList;

class Student {

    private int student_id;
    private String student_name;
    private ArrayList<Integer> grades = new ArrayList<Integer>();

    public int getStudentId() {
        return student_id;
    }

    public void setStudentId(int student_id) {
        this.student_id = student_id;
    }

    public String getStudentName() {
        return student_name;
    }

    public void setStudentName(String student_name) {
        this.student_name = student_name;
    }

    public void addGrade(int grade) {

        if (grade >= 0 && grade <= 100) {
            grades.add(grade);
        } else {
            System.out.println("Invalid grade: " + grade);
        }
    }

    public void displayGrades() {
        System.out.println("Grades: " + grades);
    }
}