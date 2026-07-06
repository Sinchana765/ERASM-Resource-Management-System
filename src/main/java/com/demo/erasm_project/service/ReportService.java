package com.demo.erasm_project.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.erasm_project.entity.Allocation;
import com.demo.erasm_project.entity.Employee;
import com.demo.erasm_project.entity.Project;
import com.demo.erasm_project.entity.ResourceRequest;
import com.demo.erasm_project.repository.AllocationRepository;
import com.demo.erasm_project.repository.EmployeeRepository;
import com.demo.erasm_project.repository.ProjectRepository;
import com.demo.erasm_project.repository.ResourceRequestRepository;

@Service
public class ReportService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private AllocationRepository allocationRepository;

    @Autowired
    private ResourceRequestRepository resourceRequestRepository;


    public Map<String, Object> getSummaryReport() {

        Map<String, Object> report =
                new LinkedHashMap<>();

        List<Employee> employees =
                employeeRepository.findAll();

        List<Project> projects =
                projectRepository.findAll();

        List<Allocation> allocations =
                allocationRepository.findAll();

        List<ResourceRequest> requests =
                resourceRequestRepository.findAll();


        long availableEmployees = employees.stream()
                .filter(Employee::isAvailable)
                .count();


        long unavailableEmployees =
                employees.size() - availableEmployees;


        long activeProjects = projects.stream()
                .filter(project ->
                        project.getStatus() != null
                        && (
                            project.getStatus()
                                .equalsIgnoreCase("ACTIVE")
                            ||
                            project.getStatus()
                                .equalsIgnoreCase("IN_PROGRESS")
                        )
                )
                .count();


        long pendingRequests = requests.stream()
                .filter(request ->
                        request.getStatus() != null
                        && request.getStatus()
                                .equalsIgnoreCase("PENDING")
                )
                .count();


        long approvedRequests = requests.stream()
                .filter(request ->
                        request.getStatus() != null
                        && request.getStatus()
                                .equalsIgnoreCase("APPROVED")
                )
                .count();


        long fulfilledRequests = requests.stream()
                .filter(request ->
                        request.getStatus() != null
                        && request.getStatus()
                                .equalsIgnoreCase("FULFILLED")
                )
                .count();


        long billableAllocations = allocations.stream()
                .filter(Allocation::isBillable)
                .count();


        report.put(
                "totalEmployees",
                employees.size()
        );

        report.put(
                "availableEmployees",
                availableEmployees
        );

        report.put(
                "unavailableEmployees",
                unavailableEmployees
        );

        report.put(
                "totalProjects",
                projects.size()
        );

        report.put(
                "activeProjects",
                activeProjects
        );

        report.put(
                "totalAllocations",
                allocations.size()
        );

        report.put(
                "billableAllocations",
                billableAllocations
        );

        report.put(
                "totalResourceRequests",
                requests.size()
        );

        report.put(
                "pendingRequests",
                pendingRequests
        );

        report.put(
                "approvedRequests",
                approvedRequests
        );

        report.put(
                "fulfilledRequests",
                fulfilledRequests
        );

        return report;
    }

    public List<Employee> getEmployeeReport() {

        return employeeRepository.findAll();
    }

    public List<Project> getProjectReport() {

        return projectRepository.findAll();
    }

    public List<Allocation> getAllocationReport() {

        return allocationRepository.findAll();
    }


    public List<ResourceRequest>
            getResourceRequestReport() {

        return resourceRequestRepository.findAll();
    }
}