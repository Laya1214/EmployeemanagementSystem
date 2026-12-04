package com.ems.service;

import java.util.ArrayList;
import java.util.List;

import com.ems.model.Employee;

public class EmployeeService {
    private final List<Employee> employees = new ArrayList<>();

    public boolean addEmployee(Employee employee) {
        if (findEmployeeById(employee.getId()) != null) {
            return false;
        }
        employees.add(employee);
        return true;
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    public Employee findEmployeeById(int id) {
        for (Employee employee : employees) {
            if (employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }

    public boolean deleteEmployee(int id) {
        Employee employee = findEmployeeById(id);
        if (employee == null) {
            return false;
        }
        employees.remove(employee);
        return true;
    }

    public boolean updateEmployee(int id, String name, String department) {
        Employee employee = findEmployeeById(id);
        if (employee == null) {
            return false;
        }
        employee.setName(name);
        employee.setDepartment(department);
        return true;
    }
}
