package com.demo.erasm_project.dto;

public class UserResponse {

	private int id;
	private String name;
	private String email;
	private boolean active;
	private String roleName;

	public UserResponse() {

	}

	public UserResponse(int id, String name,
			String email, boolean active,
			String roleName) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.active = active;
		this.roleName = roleName;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}

	@Override
	public String toString() {
		return "UserResponse [id=" + id
				+ ", name=" + name
				+ ", email=" + email
				+ ", active=" + active
				+ ", roleName=" + roleName + "]";
	}
}