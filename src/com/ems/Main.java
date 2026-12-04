package com.ems;

import java.util.List;
import java.util.Scanner;

import com.ems.model.Employee;
import com.ems.model.FullTimeEmployee;
import com.ems.model.PartTimeEmployee;
import com.ems.service.EmployeeService;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final EmployeeService employeeService = new EmployeeService();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addFullTimeEmployee();
                    break;
                case 2:
                    addPartTimeEmployee();
                    break;
                case 3:
                    displayAllEmployees();
                    break;
                case 4:
                    searchEmployee();
                    break;
                case 5:
                    updateEmployee();
                    break;
                case 6:
                    deleteEmployee();
                    break;
                case 7:
                    running = false;
                    System.out.println("Thank you for using Employee Management System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1 to 7.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
        System.out.println("1. Add Full-Time Employee");
        System.out.println("2. Add Part-Time Employee");
        System.out.println("3. Display All Employees");
        System.out.println("4. Search Employee by ID");
        System.out.println("5. Update Employee Name and Department");
        System.out.println("6. Delete Employee");
        System.out.println("7. Exit");
        System.out.println("=================================================");
    }

    private static void addFullTimeEmployee() {
        System.out.println("\n--- Add Full-Time Employee ---");
        int id = readPositiveInt("Enter employee ID: ");
        String name = readText("Enter employee name: ");
        String department = readText("Enter department: ");
        double salary = readPositiveDouble("Enter monthly salary: ");

        Employee employee = new FullTimeEmployee(id, name, department, salary);
        if (employeeService.addEmployee(employee)) {
            System.out.println("Full-time employee added successfully.");
        } else {
            System.out.println("An employee with this ID already exists.");
        }
    }

    private static void addPartTimeEmployee() {
        System.out.println("\n--- Add Part-Time Employee ---");
        int id = readPositiveInt("Enter employee ID: ");
        String name = readText("Enter employee name: ");
        String department = readText("Enter department: ");
        double rate = readPositiveDouble("Enter hourly rate: ");
        int hours = readPositiveInt("Enter hours worked: ");

        Employee employee = new PartTimeEmployee(id, name, department, rate, hours);
        if (employeeService.addEmployee(employee)) {
            System.out.println("Part-time employee added successfully.");
        } else {
            System.out.println("An employee with this ID already exists.");
        }
    }

    private static void displayAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();

        if (employees.isEmpty()) {
            System.out.println("No employee records found.");
            return;
        }

        System.out.println("\n--- Employee Records ---");
        for (Employee employee : employees) {
            // Polymorphism: the correct overridden salary method is called.
            employee.displayDetails();
        }
    }

    private static void searchEmployee() {
        int id = readPositiveInt("Enter employee ID to search: ");
        Employee employee = employeeService.findEmployeeById(id);

        if (employee == null) {
            System.out.println("Employee not found.");
        } else {
            employee.displayDetails();
        }
    }

    private static void updateEmployee() {
        int id = readPositiveInt("Enter employee ID to update: ");
        Employee existing = employeeService.findEmployeeById(id);

        if (existing == null) {
            System.out.println("Employee not found.");
            return;
        }

        String name = readText("Enter new name: ");
        String department = readText("Enter new department: ");

        if (employeeService.updateEmployee(id, name, department)) {
            System.out.println("Employee details updated successfully.");
        }
    }

    private static void deleteEmployee() {
        int id = readPositiveInt("Enter employee ID to delete: ");

        if (employeeService.deleteEmployee(id)) {
            System.out.println("Employee deleted successfully.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Value must be greater than zero.");
        }
    }

    private static double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(value) && value > 0) {
                    return value;
                }
                System.out.println("Value must be a positive number.");
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }
}
