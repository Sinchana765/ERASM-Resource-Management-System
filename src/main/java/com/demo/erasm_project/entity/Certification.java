package com.demo.erasm_project.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Certification {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String certificationName;
	private String issuingOrganization;
	private LocalDate issueDate;
	private LocalDate expiryDate;

	@ManyToOne
	@JoinColumn(name = "employee_id")
	private Employee employee;

	public Certification() {

	}

	public Certification(int id, String certificationName,
			String issuingOrganization, LocalDate issueDate,
			LocalDate expiryDate, Employee employee) {
		this.id = id;
		this.certificationName = certificationName;
		this.issuingOrganization = issuingOrganization;
		this.issueDate = issueDate;
		this.expiryDate = expiryDate;
		this.employee = employee;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCertificationName() {
		return certificationName;
	}

	public void setCertificationName(String certificationName) {
		this.certificationName = certificationName;
	}

	public String getIssuingOrganization() {
		return issuingOrganization;
	}

	public void setIssuingOrganization(String issuingOrganization) {
		this.issuingOrganization = issuingOrganization;
	}

	public LocalDate getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(LocalDate issueDate) {
		this.issueDate = issueDate;
	}

	public LocalDate getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(LocalDate expiryDate) {
		this.expiryDate = expiryDate;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}
}