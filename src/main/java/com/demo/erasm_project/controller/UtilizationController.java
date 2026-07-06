package com.demo.erasm_project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.erasm_project.dto.UtilizationDTO;
import com.demo.erasm_project.service.UtilizationService;

@RestController
@RequestMapping("/utilization")
public class UtilizationController {

    @Autowired
    private UtilizationService utilizationService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public List<UtilizationDTO> getUtilization() {

        return utilizationService.getUtilizationReport();
    }
}