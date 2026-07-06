package com.demo.erasm_project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.erasm_project.entity.Employee;
import com.demo.erasm_project.entity.EmployeeSkill;
import com.demo.erasm_project.entity.Skill;
import com.demo.erasm_project.repository.EmployeeRepository;
import com.demo.erasm_project.repository.EmployeeSkillRepository;
import com.demo.erasm_project.repository.SkillRepository;

@Service
public class EmployeeSkillService {

    @Autowired
    private EmployeeSkillRepository employeeSkillRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private SkillRepository skillRepository;


    public EmployeeSkill addEmployeeSkill(
            EmployeeSkill employeeSkill) {

        if (employeeSkill.getEmployee() == null) {
            throw new RuntimeException(
                    "Employee is required");
        }

        if (employeeSkill.getSkill() == null) {
            throw new RuntimeException(
                    "Skill is required");
        }
        Employee existingEmployee =
                employeeRepository
                        .findById(
                                employeeSkill
                                        .getEmployee()
                                        .getId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Employee does not exist"));

      
        Skill existingSkill =
                skillRepository
                        .findById(
                                employeeSkill
                                        .getSkill()
                                        .getId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Skill does not exist"));

        employeeSkill.setEmployee(existingEmployee);
        employeeSkill.setSkill(existingSkill);

        return employeeSkillRepository.save(
                employeeSkill);
    }


    public List<EmployeeSkill> getAllEmployeeSkills() {

        return employeeSkillRepository.findAll();
    }


 
    public EmployeeSkill getEmployeeSkill(int id) {

        return employeeSkillRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Employee skill with given id does not exist"));
    }


   
    public List<EmployeeSkill> getEmployeeSkillsByEmployee(
            int employeeId) {

        employeeRepository
                .findById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Employee does not exist"));

        return employeeSkillRepository
                .findByEmployeeId(employeeId);
    }


   
    public List<EmployeeSkill> getEmployeeSkillsBySkill(
            int skillId) {

        skillRepository
                .findById(skillId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Skill does not exist"));

        return employeeSkillRepository
                .findBySkillId(skillId);
    }


   
    public EmployeeSkill modifyEmployeeSkill(
            int id,
            EmployeeSkill newEmployeeSkill) {

        EmployeeSkill existingEmployeeSkill =
                employeeSkillRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Unable to find employee skill"));

        existingEmployeeSkill.setSkillLevel(
                newEmployeeSkill.getSkillLevel());

        existingEmployeeSkill.setYearsOfExperience(
                newEmployeeSkill
                        .getYearsOfExperience());


                if (newEmployeeSkill.getEmployee() != null) {

            Employee existingEmployee =
                    employeeRepository
                            .findById(
                                    newEmployeeSkill
                                            .getEmployee()
                                            .getId())
                            .orElseThrow(() ->
                                    new RuntimeException(
                                            "Employee does not exist"));

            existingEmployeeSkill.setEmployee(
                    existingEmployee);
        }


        if (newEmployeeSkill.getSkill() != null) {

            Skill existingSkill =
                    skillRepository
                            .findById(
                                    newEmployeeSkill
                                            .getSkill()
                                            .getId())
                            .orElseThrow(() ->
                                    new RuntimeException(
                                            "Skill does not exist"));

            existingEmployeeSkill.setSkill(
                    existingSkill);
        }


        return employeeSkillRepository.save(
                existingEmployeeSkill);
    }


    
    public String removeEmployeeSkill(int id) {

        EmployeeSkill existingEmployeeSkill =
                employeeSkillRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Unable to delete employee skill because it does not exist"));

        employeeSkillRepository.delete(
                existingEmployeeSkill);

        return "Employee skill removed successfully";
    }


    public List<EmployeeSkill> getMatchingEmployees(
            String skillName) {

        List<EmployeeSkill> matchingSkills =
                employeeSkillRepository
                        .findBySkillSkillNameIgnoreCase(
                                skillName);

        return matchingSkills
                .stream()
                .filter(employeeSkill ->
                        employeeSkill.getEmployee() != null
                        && employeeSkill
                                .getEmployee()
                                .isAvailable())
                .toList();
    }
}