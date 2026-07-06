package com.demo.erasm_project.mapper;

import org.springframework.stereotype.Component;

import com.demo.erasm_project.dto.UserResponse;
import com.demo.erasm_project.entity.User;

@Component
public class UserMapper {

	public UserResponse convertToResponse(User user) {

		if (user == null) {
			return null;
		}

		UserResponse response = new UserResponse();

		response.setId(user.getId());
		response.setName(user.getName());
		response.setEmail(user.getEmail());
		response.setActive(user.isActive());

		if (user.getRole() != null) {
			response.setRoleName(user.getRole().getName());
		}

		return response;
	}
}