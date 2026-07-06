package com.demo.erasm_project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.erasm_project.entity.EmployeeSkill;

@Repository
public interface EmployeeSkillRepository
        extends JpaRepository<EmployeeSkill, Integer> {

    List<EmployeeSkill> findByEmployeeId(
            int employeeId);

    List<EmployeeSkill> findBySkillId(
            int skillId);

       List<EmployeeSkill> findBySkillSkillNameIgnoreCase(
            String skillName);
}