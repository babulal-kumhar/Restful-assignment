package com.RestfulAPI.RestWebAssignment.controller;

import com.RestfulAPI.RestWebAssignment.model.Employee;
import com.RestfulAPI.RestWebAssignment.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    @GetMapping("/getAll")
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }


    @GetMapping("/getEmp/{id}")
    public Employee getEmployee(@PathVariable int id) {
        return employeeService.getEmployeeById(id);
    }


    @PostMapping("/addEmp")
    public Employee createEmployee(@RequestBody @Valid Employee employee) {
        return employeeService.addEmployee(employee);
    }


    @PutMapping("/updateEmp/{id}")
    public Employee updateEmployee(@PathVariable int id,
                                   @RequestBody Employee employee) {
        return employeeService.updateEmployee(id, employee);
    }


    @DeleteMapping("/deleteEmp/{id}")
    public String deleteEmployee(@PathVariable int id) {
        employeeService.deleteEmployee(id);
        return "Employee deleted successfully";
    }
}
