package com.demo.erasm_project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.erasm_project.entity.Role;
import com.demo.erasm_project.repository.RoleRepository;

@Service
public class RoleService {

	@Autowired
	private RoleRepository roleRepository;

	public Role addRole(Role role) {
		return roleRepository.save(role);
	}

	public List<Role> getAllRoles() {
		return roleRepository.findAll();
	}

	public Role getRole(int id) {
		Role existingRole = roleRepository.findById(id).orElse(null);

		if (existingRole == null) {
			throw new RuntimeException("Role with given id does not exist");
		}

		return existingRole;
	}

	public Role modifyRole(int id, Role newRole) {
		Role existingRole = roleRepository.findById(id).orElse(null);

		if (existingRole == null) {
			throw new RuntimeException("Unable to find role");
		}

		existingRole.setName(newRole.getName());
		existingRole.setRoleDescription(newRole.getRoleDescription());

		return roleRepository.save(existingRole);
	}

	public String removeRole(int id) {
		Role existingRole = roleRepository.findById(id).orElse(null);

		if (existingRole == null) {
			throw new RuntimeException(
					"Unable to delete role because role does not exist");
		}

		roleRepository.deleteById(id);

		return "Role removed successfully";
	}
}