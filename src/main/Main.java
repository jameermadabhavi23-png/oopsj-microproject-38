package main;

import java.util.ArrayList;

import model.Employee;
import model.Manager;
import model.Developer;
import model.Intern;

public class Main {

    public static void main(String[] args) {

        // Creating an ArrayList of Employee type
        ArrayList<Employee> employees = new ArrayList<>();

        // Creating different employee objects
        employees.add(new Manager(101, "Rahul", 50000, 10000));

        employees.add(new Developer(102, "Aman", 500, 160));

        employees.add(new Intern(103, "Sameer", 15000));

        // Display payroll information
        System.out.println("==================================");
        System.out.println("    EMPLOYEE HIERARCHY PAYROLL");
        System.out.println("==================================");

        // Processing mixed employee objects
        for (Employee emp : employees) {

            System.out.println("\n----------------------------------");

            emp.displayDetails();

            System.out.println("----------------------------------");
        }

        // Calculate total payroll
        double totalPayroll = 0;

        for (Employee emp : employees) {

            totalPayroll += emp.calculateSalary();
        }

        System.out.println("\n==================================");
        System.out.println("Total Employee Payroll: "
                           + totalPayroll);
        System.out.println("==================================");
    }
}