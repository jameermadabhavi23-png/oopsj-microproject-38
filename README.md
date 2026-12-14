# oopsj-microproject-38
micro project on Employee Hierarchy payroll


# Employee Hierarchy Payroll System

## 1. Project Overview

The Employee Hierarchy Payroll System is a Java-based console application developed to demonstrate Object-Oriented Programming concepts.

The application manages three types of employees: Manager, Developer, and Intern. Each employee has a different salary calculation method.

The project uses inheritance, method overriding, the super keyword, and runtime polymorphism to calculate and display employee salaries.

## 2. Objectives

- To understand inheritance in Java.
- To implement method overriding.
- To demonstrate the use of the super keyword.
- To understand runtime polymorphism.
- To organize Java classes using packages.
- To process multiple employee objects using ArrayList.

## 3. Technologies Used

- Programming Language: Java
- IDE: Visual Studio Code
- Java Concepts: OOP, Inheritance, Polymorphism, Method Overriding
- Collection Framework: ArrayList

## 4. Project Structure

```text
EmployeeHierarchyPayroll/
│
├── README.md
│
├── src/
│   ├── model/
│   │   ├── Employee.java
│   │   ├── Manager.java
│   │   ├── Developer.java
│   │   └── Intern.java
│   │
│   └── main/
│       └── Main.java
│
└── output/
    └── sample-output.txt
```

## 5. Class Description

### Employee.java
The abstract base class containing common employee attributes and the abstract calculateSalary() method.

### Manager.java
Inherits Employee and calculates salary by adding a bonus to the basic salary.

### Developer.java
Inherits Employee and calculates salary using the hourly rate and hours worked.

### Intern.java
Inherits Employee and calculates salary using a fixed monthly stipend.

### Main.java
The main application class that creates employee objects, stores them in an ArrayList, and displays their payroll information.

## 6. OOP Concepts Implemented

| Concept | Implementation |
|---|---|
| Inheritance | Manager, Developer and Intern extend Employee |
| Method Overriding | Each subclass overrides calculateSalary() |
| super Keyword | Calls the parent constructor and parent displayDetails() |
| Polymorphism | Employee reference stores different subclass objects |
| Abstraction | Employee is an abstract class |
| Packages | Classes organized into model and main packages |
| Collections | ArrayList stores multiple employee objects |

## 7. Salary Calculation

- Manager Salary = Basic Salary + Bonus
- Developer Salary = Hourly Rate × Hours Worked
- Intern Salary = Fixed Monthly Stipend

## 8. Execution Steps

1. Open the project in Visual Studio Code.
2. Ensure Java JDK is installed.
3. Open the terminal in the project root directory.
4. Compile the Java files:

```bash
javac -d out src/model/*.java src/main/Main.java
```

5. Execute the application:

```bash
java -cp out main.Main
```

## 9. Conclusion

The Employee Hierarchy Payroll System demonstrates how Java OOP concepts can be used to build a structured application.

It shows how inheritance reduces code duplication, method overriding allows different salary calculations, and runtime polymorphism enables multiple employee types to be processed through a common parent-class reference.