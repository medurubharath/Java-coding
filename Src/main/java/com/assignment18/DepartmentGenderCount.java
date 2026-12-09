package com.assignment18;

import java.util.List;
import java.util.ArrayList;

public class DepartmentGenderCount {
    public static void main(String[] args) {
        List<Employee> empList = EmployeeData.getEmployees();
        List<String> departments = new ArrayList<String>();
        for (Employee emp : empList) {
            if (!departments.contains(emp.depName)) {
                departments.add(emp.depName);
            }
        }

        for (String department : departments) {
            int male = 0;
            int female = 0;
            for (Employee emp : empList) {
                if (emp.depName.equals(department)) {
                    if (emp.gender.equals("Male")) {
                        male++;
                    } else if (emp.gender.equals("Female")) {
                        female++;
                    }
                }
            }
            System.out.println(department + " : Male = " + male + ", Female = " + female);
        }
    }
}
