package com.demo.erasm_project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.demo.erasm_project.entity.Role;
import com.demo.erasm_project.service.RoleService;

@RestController
@RequestMapping("/roles")
public class RoleController {

	@Autowired
	private RoleService roleService;

	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public Role addRole(@RequestBody Role role) {
		return roleService.addRole(role);
	}

	@GetMapping
	@PreAuthorize("hasRole('ADMIN')")
	public List<Role> getAllRoles() {
		return roleService.getAllRoles();
	}

	@GetMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public Role getRole(@PathVariable int id) {
		return roleService.getRole(id);
	}

	@PutMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public Role modifyRole(
			@PathVariable int id,
			@RequestBody Role role) {

		return roleService.modifyRole(id, role);
	}

	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public String removeRole(@PathVariable int id) {
		return roleService.removeRole(id);
	}
}