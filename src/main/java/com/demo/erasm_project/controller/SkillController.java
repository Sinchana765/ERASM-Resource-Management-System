package com.demo.erasm_project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.demo.erasm_project.entity.Skill;
import com.demo.erasm_project.service.SkillService;

@RestController
@RequestMapping("/skills")
public class SkillController {

    @Autowired
    private SkillService skillService;


  
    @PostMapping
    public Skill addSkill(
            @RequestBody Skill skill) {

        return skillService.addSkill(skill);
    }


    @GetMapping
    public List<Skill> getAllSkills() {

        return skillService.getAllSkills();
    }

    @GetMapping("/{id}")
    public Skill getSkill(
            @PathVariable int id) {

        return skillService.getSkill(id);
    }

    @PutMapping("/{id}")
    public Skill modifySkill(
            @PathVariable int id,
            @RequestBody Skill skill) {

        return skillService.modifySkill(
                id, skill);
    }


    @DeleteMapping("/{id}")
    public String removeSkill(
            @PathVariable int id) {

        return skillService.removeSkill(id);
    }
}