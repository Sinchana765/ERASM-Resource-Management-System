package com.demo.erasm_project.dto;

public class EmployeeDTO {

	private int id;
	private String employeeCode;
	private String designation;
	private String department;
	private String phoneNumber;
	private boolean available;
	private int userId;
	private String userName;
	private String userEmail;

	public EmployeeDTO() {

	}

	public EmployeeDTO(int id, String employeeCode,
			String designation, String department,
			String phoneNumber, boolean available,
			int userId, String userName,
			String userEmail) {

		this.id = id;
		this.employeeCode = employeeCode;
		this.designation = designation;
		this.department = department;
		this.phoneNumber = phoneNumber;
		this.available = available;
		this.userId = userId;
		this.userName = userName;
		this.userEmail = userEmail;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getEmployeeCode() {
		return employeeCode;
	}

	public void setEmployeeCode(String employeeCode) {
		this.employeeCode = employeeCode;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	@Override
	public String toString() {
		return "EmployeeDTO [id=" + id
				+ ", employeeCode=" + employeeCode
				+ ", designation=" + designation
				+ ", department=" + department
				+ ", phoneNumber=" + phoneNumber
				+ ", available=" + available
				+ ", userId=" + userId
				+ ", userName=" + userName
				+ ", userEmail=" + userEmail + "]";
	}
}