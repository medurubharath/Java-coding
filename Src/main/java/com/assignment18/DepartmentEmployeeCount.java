package com.assignment18;

import java.util.List;
import java.util.ArrayList;

public class DepartmentEmployeeCount {
    public static void main(String[] args) {
        List<Employee> empList = EmployeeData.getEmployees();
        List<String> departments = new ArrayList<String>();
        for (Employee emp : empList) {
            if (!departments.contains(emp.depName)) {
                departments.add(emp.depName);
            }
        }

        for (String department : departments) {
            int count = 0;
            for (Employee emp : empList) {
                if (emp.depName.equals(department)) {
                    count++;
                }
            }
            System.out.println(department + " : " + count);
        }
    }
}
