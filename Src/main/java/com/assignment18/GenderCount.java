package com.assignment18;

import java.util.List;

public class GenderCount {
    public static void main(String[] args) {
        List<Employee> empList = EmployeeData.getEmployees();

        int male = 0;
        int female = 0;
        for (Employee emp : empList) {
            if (emp.gender.equals("Male")) {
                male++;
            } else if (emp.gender.equals("Female")) {
                female++;
            }
        }
        System.out.println("Male: " + male);
        System.out.println("Female: " + female);
    }
}
