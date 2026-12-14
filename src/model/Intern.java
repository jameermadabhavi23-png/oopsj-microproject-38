package model;

public class Intern extends Employee {

    private double stipend;

    // Constructor
    public Intern(int employeeId, String name, double stipend) {

        super(employeeId, name);

        this.stipend = stipend;
    }

    // Overriding calculateSalary()
    @Override
    public double calculateSalary() {

        return stipend;
    }

    // Overriding displayDetails()
    @Override
    public void displayDetails() {

        super.displayDetails();

        System.out.println("Designation: Intern");
        System.out.println("Monthly Stipend: " + stipend);
        System.out.println("Total Salary: " + calculateSalary());
    }
}