package com.demo.erasm_project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.erasm_project.entity.Project;
import com.demo.erasm_project.repository.ProjectRepository;

@Service
public class ProjectService {

	@Autowired
	private ProjectRepository projectRepository;

	public Project addProject(Project project) {
		return projectRepository.save(project);
	}

	public List<Project> getAllProjects() {
		return projectRepository.findAll();
	}

	public Project getProject(int id) {
		Project existingProject =
				projectRepository.findById(id).orElse(null);

		if (existingProject == null) {
			throw new RuntimeException(
					"Project with given id does not exist");
		}

		return existingProject;
	}

	public Project modifyProject(int id, Project newProject) {
		Project existingProject =
				projectRepository.findById(id).orElse(null);

		if (existingProject == null) {
			throw new RuntimeException(
					"Unable to find project");
		}

		existingProject.setProjectName(
				newProject.getProjectName());

		existingProject.setClientName(
				newProject.getClientName());

		existingProject.setStartDate(
				newProject.getStartDate());

		existingProject.setEndDate(
				newProject.getEndDate());

		existingProject.setTechnologyStack(
				newProject.getTechnologyStack());

		existingProject.setBudget(
				newProject.getBudget());

		existingProject.setStatus(
				newProject.getStatus());

		return projectRepository.save(existingProject);
	}

	public String removeProject(int id) {
		Project existingProject =
				projectRepository.findById(id).orElse(null);

		if (existingProject == null) {
			throw new RuntimeException(
					"Unable to delete project because project does not exist");
		}

		projectRepository.deleteById(id);

		return "Project removed successfully";
	}
}