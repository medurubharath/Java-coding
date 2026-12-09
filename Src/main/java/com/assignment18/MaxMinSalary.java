package com.assignment18;

import java.util.List;

public class MaxMinSalary {
    public static void main(String[] args) {
        List<Employee> empList = EmployeeData.getEmployees();

        Employee max = empList.get(0);
        Employee min = empList.get(0);
        for (Employee emp : empList) {
            if (emp.salary > max.salary) {
                max = emp;
            }
            if (emp.salary < min.salary) {
                min = emp;
            }
        }
        System.out.println("Maximum salary: " + max.salary + " - " + max.empName);
        System.out.println("Minimum salary: " + min.salary + " - " + min.empName);
    }
}
