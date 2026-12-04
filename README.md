# Employee Management System (Core Java)

A beginner-friendly console application demonstrating the four pillars of OOP.

## Requirements
- JDK 8 or later
- Eclipse, IntelliJ IDEA, or VS Code (optional)

## Project structure

```text
EmployeeManagementSystem/
├── README.md
└── src/
    └── com/
        └── ems/
            ├── Main.java
            ├── model/
            │   ├── Employee.java
            │   ├── FullTimeEmployee.java
            │   └── PartTimeEmployee.java
            └── service/
                └── EmployeeService.java
```

## How to run

### Option 1: Terminal
Open a terminal in the project folder and run:

```bash
javac -d out src/com/ems/model/*.java src/com/ems/service/*.java src/com/ems/Main.java
java -cp out com.ems.Main
```

### Option 2: Eclipse
1. Create a Java Project named `EmployeeManagementSystem`.
2. Copy the `src/com` folder from this project into the project's `src` folder.
3. Open `Main.java`.
4. Right-click and choose **Run As → Java Application**.

## Features
1. Add full-time employee
2. Add part-time employee
3. View all employees
4. Search employee by ID
5. Update employee details
6. Delete employee
7. Calculate and display salary

## Salary calculation
- Full-time: monthly salary
- Part-time: hourly rate × hours worked

## OOP concepts
- **Abstraction:** `Employee` is an abstract class with an abstract `calculateSalary()` method.
- **Encapsulation:** Employee fields are private and accessed through getters/setters.
- **Inheritance:** `FullTimeEmployee` and `PartTimeEmployee` extend `Employee`.
- **Polymorphism:** Both subclasses provide their own `calculateSalary()` implementation. The service stores them as `Employee` references and calls the overridden method.

## Notes
- Data is stored in an `ArrayList`, so it is available only while the program is running.
- Restarting the program clears the employee records. File/database persistence can be added as a next step.

#git practice
