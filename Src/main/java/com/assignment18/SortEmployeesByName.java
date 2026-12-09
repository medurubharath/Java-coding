package com.assignment18;

import java.util.List;
import java.util.Collections;
import java.util.Comparator;

public class SortEmployeesByName {
    public static void main(String[] args) {
        List<Employee> empList = EmployeeData.getEmployees();

        Collections.sort(empList, new Comparator<Employee>() {
            public int compare(Employee e1, Employee e2) {
                return e1.empName.compareTo(e2.empName);
            }
        });
        for (Employee emp : empList) {
            System.out.println(emp);
        }
    }
}
