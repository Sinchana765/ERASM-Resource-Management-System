package com.demo.erasm_project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.demo.erasm_project.entity.Allocation;
import com.demo.erasm_project.service.AllocationService;

@RestController
@RequestMapping("/allocations")
public class AllocationController {

    @Autowired
    private AllocationService allocationService;
   
    @PostMapping
    public Allocation addAllocation(
            @RequestBody Allocation allocation) {

        return allocationService
                .addAllocation(allocation);
    }
    
    @GetMapping
    public List<Allocation> getAllAllocations() {

        return allocationService
                .getAllAllocations();
    }

    @GetMapping("/{id}")
    public Allocation getAllocation(
            @PathVariable int id) {

        return allocationService
                .getAllocation(id);
    }

    @PutMapping("/{id}")
    public Allocation modifyAllocation(
            @PathVariable int id,
            @RequestBody Allocation allocation) {

        return allocationService
                .modifyAllocation(
                        id,
                        allocation);
    }

    @DeleteMapping("/{id}")
    public String removeAllocation(
            @PathVariable int id) {

        return allocationService
                .removeAllocation(id);
    }

    @GetMapping("/employee/{employeeId}")
    public List<Allocation> getAllocationsByEmployee(
            @PathVariable int employeeId) {

        return allocationService
                .getAllocationsByEmployee(
                        employeeId);
    }
    @GetMapping("/employee/{employeeId}/total")
    public double getTotalAllocation(
            @PathVariable int employeeId) {

        return allocationService
                .getTotalAllocation(
                        employeeId);
    }


    @GetMapping("/employee/{employeeId}/remaining")
    public double getRemainingAllocation(
            @PathVariable int employeeId) {

        return allocationService
                .getRemainingAllocation(
                        employeeId);
    }

    @PostMapping("/auto-allocate/{requestId}")
    public List<Allocation> autoAllocateEmployees(
            @PathVariable int requestId) {

        return allocationService
                .autoAllocateEmployees(
                        requestId);
    }
}