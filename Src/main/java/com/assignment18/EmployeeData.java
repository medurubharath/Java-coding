package com.assignment18;

import java.util.ArrayList;
import java.util.List;

public class EmployeeData {
    public static List<Employee> getEmployees() {
        List<Employee> empList = new ArrayList<Employee>();
        empList.add(new Employee(101, "Lohith", "CSE", "Male", "active", 2000));
        empList.add(new Employee(102, "Sankar", "EEE", "Male", "inactive", 25000));
        empList.add(new Employee(103, "Sankar1", "EEE", "Male", "inactive", 25000));
        empList.add(new Employee(104, "Priya", "CSE", "Female", "active", 35000));
        empList.add(new Employee(105, "Divya", "ECE", "Female", "active", 30000));
        empList.add(new Employee(106, "Ravi", "ECE", "Male", "inactive", 40000));
        empList.add(new Employee(107, "Sneha", "CSE", "Female", "active", 45000));
        return empList;
    }
}
