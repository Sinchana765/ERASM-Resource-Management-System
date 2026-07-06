package com.demo.erasm_project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.erasm_project.entity.Employee;
import com.demo.erasm_project.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;
    @PostMapping
    public Employee addEmployee(
            @RequestBody Employee employee) {

        return employeeService.addEmployee(employee);
    }

  
    @GetMapping
    public List<Employee> getAllEmployees() {

        return employeeService.getAllEmployees();
    }


    @GetMapping("/{id}")
    public Employee getEmployee(
            @PathVariable int id) {

        return employeeService.getEmployee(id);
    }

   
    @PutMapping("/{id}")
    public Employee modifyEmployee(
            @PathVariable int id,
            @RequestBody Employee employee) {

        return employeeService.modifyEmployee(id, employee);
    }

  
    @DeleteMapping("/{id}")
    public String removeEmployee(
            @PathVariable int id) {

        return employeeService.removeEmployee(id);
    }
}