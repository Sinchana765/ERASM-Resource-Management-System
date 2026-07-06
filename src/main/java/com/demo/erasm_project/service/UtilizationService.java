package com.demo.erasm_project.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.erasm_project.dto.UtilizationDTO;
import com.demo.erasm_project.entity.Allocation;
import com.demo.erasm_project.entity.Employee;
import com.demo.erasm_project.repository.AllocationRepository;
import com.demo.erasm_project.repository.EmployeeRepository;

@Service
public class UtilizationService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private AllocationRepository allocationRepository;

    public List<UtilizationDTO> getUtilizationReport() {

        List<Employee> employees =
                employeeRepository.findAll();

        List<Allocation> allocations =
                allocationRepository.findAll();

        List<UtilizationDTO> report =
                new ArrayList<>();

        for (Employee employee : employees) {

            double allocatedPercentage = 0.0;
            double billablePercentage = 0.0;

            for (Allocation allocation : allocations) {

                if (allocation.getEmployee() != null
                        && allocation.getEmployee().getId()
                                == employee.getId()) {

                    allocatedPercentage +=
                            allocation.getAllocationPercentage();

                    if (allocation.isBillable()) {
                        billablePercentage +=
                                allocation.getAllocationPercentage();
                    }
                }
            }

            allocatedPercentage =
                    Math.min(allocatedPercentage, 100.0);

            billablePercentage =
                    Math.min(billablePercentage, 100.0);

            double benchPercentage =
                    Math.max(
                            0.0,
                            100.0 - allocatedPercentage
                    );

            UtilizationDTO dto =
                    new UtilizationDTO(
                            employee.getId(),
                            employee.getEmployeeCode(),
                            allocatedPercentage,
                            billablePercentage,
                            benchPercentage
                    );

            report.add(dto);
        }

        return report;
    }
}