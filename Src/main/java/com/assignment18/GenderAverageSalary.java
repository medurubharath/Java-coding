package com.assignment18;

import java.util.List;

public class GenderAverageSalary {
    public static void main(String[] args) {
        List<Employee> empList = EmployeeData.getEmployees();

        String[] genders = {"Male", "Female"};
        for (String gender : genders) {
            double total = 0;
            int count = 0;
            for (Employee emp : empList) {
                if (emp.gender.equals(gender)) {
                    total += emp.salary;
                    count++;
                }
            }
            if (count > 0) {
                System.out.printf("%s : %.2f%n", gender, total / count);
            }
        }
    }
}
