package com.demo.erasm_project.mapper;

import org.springframework.stereotype.Component;

import com.demo.erasm_project.dto.EmployeeDTO;
import com.demo.erasm_project.entity.Employee;

@Component
public class EmployeeMapper {

	public EmployeeDTO convertToDTO(Employee employee) {

		if (employee == null) {
			return null;
		}

		EmployeeDTO dto = new EmployeeDTO();

		dto.setId(employee.getId());
		dto.setEmployeeCode(employee.getEmployeeCode());
		dto.setDesignation(employee.getDesignation());
		dto.setDepartment(employee.getDepartment());
		dto.setPhoneNumber(employee.getPhoneNumber());
		dto.setAvailable(employee.isAvailable());

		if (employee.getUser() != null) {
			dto.setUserId(employee.getUser().getId());
			dto.setUserName(employee.getUser().getName());
			dto.setUserEmail(employee.getUser().getEmail());
		}

		return dto;
	}
}