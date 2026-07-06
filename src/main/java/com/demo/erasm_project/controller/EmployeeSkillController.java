package com.demo.erasm_project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.demo.erasm_project.entity.EmployeeSkill;
import com.demo.erasm_project.service.EmployeeSkillService;

@RestController
@RequestMapping("/employee-skills")
public class EmployeeSkillController {

    @Autowired
    private EmployeeSkillService employeeSkillService;


   
    @PostMapping
    public EmployeeSkill addEmployeeSkill(
            @RequestBody EmployeeSkill employeeSkill) {

        return employeeSkillService
                .addEmployeeSkill(employeeSkill);
    }

    @GetMapping
    public List<EmployeeSkill> getAllEmployeeSkills() {

        return employeeSkillService
                .getAllEmployeeSkills();
    }

    @GetMapping("/{id}")
    public EmployeeSkill getEmployeeSkill(
            @PathVariable int id) {

        return employeeSkillService
                .getEmployeeSkill(id);
    }

    @GetMapping("/employee/{employeeId}")
    public List<EmployeeSkill> getSkillsByEmployee(
            @PathVariable int employeeId) {

        return employeeSkillService
                .getEmployeeSkillsByEmployee(
                        employeeId);
    }


    @GetMapping("/skill/{skillId}")
    public List<EmployeeSkill> getEmployeesBySkill(
            @PathVariable int skillId) {

        return employeeSkillService
                .getEmployeeSkillsBySkill(
                        skillId);
    }

   
    @GetMapping("/match/{skillName}")
    public List<EmployeeSkill> getMatchingEmployees(
            @PathVariable String skillName) {

        return employeeSkillService
                .getMatchingEmployees(
                        skillName);
    }


  
    @PutMapping("/{id}")
    public EmployeeSkill modifyEmployeeSkill(
            @PathVariable int id,
            @RequestBody EmployeeSkill employeeSkill) {

        return employeeSkillService
                .modifyEmployeeSkill(
                        id,
                        employeeSkill);
    }

    @DeleteMapping("/{id}")
    public String removeEmployeeSkill(
            @PathVariable int id) {

        return employeeSkillService
                .removeEmployeeSkill(id);
    }
}