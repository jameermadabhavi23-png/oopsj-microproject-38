package model;

public abstract class Employee {

    protected int employeeId;
    protected String name;

    // Constructor
    public Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    // Abstract method
    public abstract double calculateSalary();

    // Display employee details
    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
    }
}