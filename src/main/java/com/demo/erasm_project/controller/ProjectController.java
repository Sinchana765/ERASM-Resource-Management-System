package com.demo.erasm_project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.demo.erasm_project.entity.Project;
import com.demo.erasm_project.service.ProjectService;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @PostMapping
    public Project addProject(
            @RequestBody Project project) {

        return projectService.addProject(project);
    }

    @GetMapping
    public List<Project> getAllProjects() {

        return projectService.getAllProjects();
    }

    @GetMapping("/{id}")
    public Project getProject(
            @PathVariable int id) {

        return projectService.getProject(id);
    }

    @PutMapping("/{id}")
    public Project modifyProject(
            @PathVariable int id,
            @RequestBody Project project) {

        return projectService.modifyProject(id, project);
    }

    @DeleteMapping("/{id}")
    public String removeProject(
            @PathVariable int id) {

        return projectService.removeProject(id);
    }
}