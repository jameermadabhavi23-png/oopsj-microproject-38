package model;

public class Manager extends Employee {

    private double basicSalary;
    private double bonus;

    // Constructor
    public Manager(int employeeId, String name,
                   double basicSalary, double bonus) {

        super(employeeId, name);

        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    // Overriding calculateSalary()
    @Override
    public double calculateSalary() {
        return basicSalary + bonus;
    }

    // Overriding displayDetails()
    @Override
    public void displayDetails() {

        super.displayDetails();

        System.out.println("Designation: Manager");
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateSalary());
    }
}