package model;

public class Developer extends Employee {

    private double hourlyRate;
    private int hoursWorked;

    // Constructor
    public Developer(int employeeId, String name,
                     double hourlyRate, int hoursWorked) {

        super(employeeId, name);

        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    // Overriding calculateSalary()
    @Override
    public double calculateSalary() {

        return hourlyRate * hoursWorked;
    }

    // Overriding displayDetails()
    @Override
    public void displayDetails() {

        super.displayDetails();

        System.out.println("Designation: Developer");
        System.out.println("Hourly Rate: " + hourlyRate);
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Total Salary: " + calculateSalary());
    }
}