package com.demo.erasm_project.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.erasm_project.entity.Allocation;
import com.demo.erasm_project.entity.Employee;
import com.demo.erasm_project.entity.Project;
import com.demo.erasm_project.entity.ResourceRequest;
import com.demo.erasm_project.service.ReportService;

@RestController
@RequestMapping("/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;


    @GetMapping("/summary")
    public Map<String, Object> getSummaryReport() {

        return reportService.getSummaryReport();
    }


    @GetMapping("/employees")
    public List<Employee> getEmployeeReport() {

        return reportService.getEmployeeReport();
    }

    
    @GetMapping("/projects")
    public List<Project> getProjectReport() {

        return reportService.getProjectReport();
    }

    @GetMapping("/allocations")
    public List<Allocation> getAllocationReport() {

        return reportService.getAllocationReport();
    }

    @GetMapping("/resource-requests")
    public List<ResourceRequest>
            getResourceRequestReport() {

        return reportService
                .getResourceRequestReport();
    }
}