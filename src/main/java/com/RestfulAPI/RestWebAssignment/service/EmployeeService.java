package com.RestfulAPI.RestWebAssignment.service;

import com.RestfulAPI.RestWebAssignment.exception.ResourceNotFoundException;
import com.RestfulAPI.RestWebAssignment.model.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    private List<Employee> employees = new ArrayList<>();

    public EmployeeService() {
        employees.add(new Employee(1, "Babulal", 21));
        employees.add(new Employee(2, "Anshul", 22));
        employees.add(new Employee(3, "Anmol" , 22));
    }


    public List<Employee> getAllEmployees() {
        return employees;
    }


    public Employee getEmployeeById(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                return e;
            }
        }
        throw  new ResourceNotFoundException("Resource not found with id " + id);

    }


    public Employee addEmployee(Employee employee) {
        employees.add(employee);
        return employee;
    }


    public Employee updateEmployee(int id, Employee updatedEmployee) {
        Employee existing = getEmployeeById(id);
        existing.setName(updatedEmployee.getName());
        existing.setAge(updatedEmployee.getAge());
        return existing;
    }


    public void deleteEmployee(int id) {
        Employee existing = getEmployeeById(id);
        employees.remove(existing);
    }
}