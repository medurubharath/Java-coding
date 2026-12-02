package com.assignment12;


public class StudentMain {

    public static void main(String[] args) {

        Student student = new Student();

        student.setStudentId(101);
        student.setStudentName("Ravi");

        student.addGrade(85);
        student.addGrade(90);
        student.addGrade(75);
        student.addGrade(110);

        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Student Name: " + student.getStudentName());

        student.displayGrades();
    }
}