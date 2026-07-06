package com.demo.erasm_project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.erasm_project.entity.Employee;
import com.demo.erasm_project.entity.Role;
import com.demo.erasm_project.entity.User;
import com.demo.erasm_project.repository.EmployeeRepository;
import com.demo.erasm_project.repository.RoleRepository;
import com.demo.erasm_project.repository.UserRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;


   
    public Employee addEmployee(Employee employee) {

        if (employee.getUser() == null) {
            throw new RuntimeException("User is required");
        }

        if (employee.getRole() == null) {
            throw new RuntimeException("Role is required");
        }

        
        User existingUser = userRepository
                .findById(employee.getUser().getId())
                .orElseThrow(() ->
                        new RuntimeException("User does not exist"));

    
        Role existingRole = roleRepository
                .findById(employee.getRole().getRoleId())
                .orElseThrow(() ->
                        new RuntimeException("Role does not exist"));

       
        employee.setUser(existingUser);
        employee.setRole(existingRole);

        return employeeRepository.save(employee);
    }


    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }


  
    public Employee getEmployee(int id) {

        return employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Employee with given id does not exist"));
    }


    public Employee modifyEmployee(
            int id,
            Employee newEmployee) {

        Employee existingEmployee =
                employeeRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Unable to find employee"));

        existingEmployee.setEmployeeCode(
                newEmployee.getEmployeeCode());

        existingEmployee.setDesignation(
                newEmployee.getDesignation());

        existingEmployee.setDepartment(
                newEmployee.getDepartment());

        existingEmployee.setPhoneNumber(
                newEmployee.getPhoneNumber());

        existingEmployee.setAvailable(
                newEmployee.isAvailable());


        if (newEmployee.getUser() != null) {

            User existingUser = userRepository
                    .findById(newEmployee.getUser().getId())
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "User does not exist"));

            existingEmployee.setUser(existingUser);
        }


      
        if (newEmployee.getRole() != null) {

            Role existingRole = roleRepository
                    .findById(newEmployee.getRole().getRoleId())
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Role does not exist"));

            existingEmployee.setRole(existingRole);
        }


        return employeeRepository.save(existingEmployee);
    }


    
    public String removeEmployee(int id) {

        Employee existingEmployee =
                employeeRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Unable to delete employee because employee does not exist"));

        employeeRepository.delete(existingEmployee);

        return "Employee removed successfully";
    }
}