package com.assignment18;

import java.util.List;

public class AllDepartmentsTotalSalary {
    public static void main(String[] args) {
        List<Employee> empList = EmployeeData.getEmployees();

        double total = 0;
        for (Employee emp : empList) {
            total += emp.salary;
        }
        System.out.println("Total salary: " + total);
    }
}
