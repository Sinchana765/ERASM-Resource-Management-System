package com.demo.erasm_project.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class ResourceRequest {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String requiredSkill;
	private int requiredCount;
	private String status;
	private LocalDateTime requestedAt;

	@ManyToOne
	@JoinColumn(name = "project_id")
	private Project project;

	public ResourceRequest() {

	}

	public ResourceRequest(int id, String requiredSkill,
			int requiredCount, String status,
			LocalDateTime requestedAt, Project project) {
		this.id = id;
		this.requiredSkill = requiredSkill;
		this.requiredCount = requiredCount;
		this.status = status;
		this.requestedAt = requestedAt;
		this.project = project;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getRequiredSkill() {
		return requiredSkill;
	}

	public void setRequiredSkill(String requiredSkill) {
		this.requiredSkill = requiredSkill;
	}

	public int getRequiredCount() {
		return requiredCount;
	}

	public void setRequiredCount(int requiredCount) {
		this.requiredCount = requiredCount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDateTime getRequestedAt() {
		return requestedAt;
	}

	public void setRequestedAt(LocalDateTime requestedAt) {
		this.requestedAt = requestedAt;
	}

	public Project getProject() {
		return project;
	}

	public void setProject(Project project) {
		this.project = project;
	}
}