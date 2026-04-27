package com.example.employees.controller;

import com.example.employees.model.Employee;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private List<Employee> employees = new ArrayList<>();

    // CREATE
    @PostMapping
    public Employee addEmployee(@RequestBody @Valid Employee employee) {
        employees.add(employee);
        return employee;
    }

    // READ ALL
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employees;
    }

    // READ BY INDEX (פשוט ללימוד)
    @GetMapping("/{index}")
    public Employee getByIndex(@PathVariable int index) {
        return employees.get(index);
    }

    // UPDATE
    @PutMapping("/{index}")
    public Employee updateEmployee(@PathVariable int index,
                                   @RequestBody @Valid Employee employee) {
        employees.set(index, employee);
        return employee;
    }

    // DELETE
    @DeleteMapping("/{index}")
    public String deleteEmployee(@PathVariable int index) {
        employees.remove(index);
        return "Employee deleted";
    }
}
