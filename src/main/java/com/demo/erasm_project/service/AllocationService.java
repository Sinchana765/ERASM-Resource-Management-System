package com.demo.erasm_project.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.erasm_project.entity.Allocation;
import com.demo.erasm_project.entity.AuditLog;
import com.demo.erasm_project.entity.Employee;
import com.demo.erasm_project.entity.EmployeeSkill;
import com.demo.erasm_project.entity.Project;
import com.demo.erasm_project.entity.ResourceRequest;
import com.demo.erasm_project.repository.AllocationRepository;
import com.demo.erasm_project.repository.AuditLogRepository;
import com.demo.erasm_project.repository.EmployeeRepository;
import com.demo.erasm_project.repository.EmployeeSkillRepository;
import com.demo.erasm_project.repository.ProjectRepository;
import com.demo.erasm_project.repository.ResourceRequestRepository;

@Service
public class AllocationService {

    @Autowired
    private AllocationRepository allocationRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Autowired
    private EmployeeSkillRepository employeeSkillRepository;

    @Autowired
    private ResourceRequestRepository resourceRequestRepository;

    public Allocation addAllocation(
            Allocation allocation) {

        if (allocation.getEmployee() == null) {
            throw new RuntimeException(
                    "Employee is required");
        }

        if (allocation.getProject() == null) {
            throw new RuntimeException(
                    "Project is required");
        }

        int employeeId =
                allocation
                        .getEmployee()
                        .getId();

        int projectId =
                allocation
                        .getProject()
                        .getId();

        Employee employee =
                employeeRepository
                        .findById(employeeId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Employee not found"));

        Project project =
                projectRepository
                        .findById(projectId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Project not found"));

        double requestedPercentage =
                allocation
                        .getAllocationPercentage();

        if (requestedPercentage <= 0
                || requestedPercentage > 100) {

            throw new RuntimeException(
                    "Allocation percentage must be between 1 and 100");
        }

        List<Allocation> employeeAllocations =
                allocationRepository
                        .findByEmployeeId(
                                employeeId);

        double currentTotal = 0.0;

        for (Allocation existingAllocation
                : employeeAllocations) {

            currentTotal =
                    currentTotal
                    + existingAllocation
                            .getAllocationPercentage();
        }

        if (currentTotal
                + requestedPercentage > 100) {

            throw new RuntimeException(
                    "Employee allocation cannot exceed 100%. "
                    + "Current allocation: "
                    + currentTotal
                    + "%. Requested allocation: "
                    + requestedPercentage
                    + "%");
        }

        allocation.setEmployee(
                employee);

        allocation.setProject(
                project);

        Allocation savedAllocation =
                allocationRepository
                        .save(allocation);

        double newTotal =
                currentTotal
                + requestedPercentage;

        if (newTotal >= 100.0) {

            employee.setAvailable(
                    false);

        } else {

            employee.setAvailable(
                    true);
        }

        employeeRepository.save(
                employee);

        createAuditLog(
                "CREATE",
                savedAllocation.getId(),
                "Admin");

        return savedAllocation;
    }

    public List<Allocation> getAllAllocations() {

        return allocationRepository
                .findAll();
    }

    public Allocation getAllocation(
            int id) {

        return allocationRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Allocation with given id does not exist"));
    }


    public Allocation modifyAllocation(
            int id,
            Allocation newAllocation) {

        Allocation existingAllocation =
                allocationRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Unable to find allocation"));

        if (newAllocation.getEmployee() == null) {

            throw new RuntimeException(
                    "Employee is required");
        }

        if (newAllocation.getProject() == null) {

            throw new RuntimeException(
                    "Project is required");
        }

        int employeeId =
                newAllocation
                        .getEmployee()
                        .getId();

        int projectId =
                newAllocation
                        .getProject()
                        .getId();

        Employee employee =
                employeeRepository
                        .findById(employeeId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Employee not found"));

        Project project =
                projectRepository
                        .findById(projectId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Project not found"));

        double requestedPercentage =
                newAllocation
                        .getAllocationPercentage();

        if (requestedPercentage <= 0
                || requestedPercentage > 100) {

            throw new RuntimeException(
                    "Allocation percentage must be between 1 and 100");
        }

        List<Allocation> employeeAllocations =
                allocationRepository
                        .findByEmployeeId(
                                employeeId);

        double otherAllocationTotal =
                0.0;

        for (Allocation allocation
                : employeeAllocations) {

            if (allocation.getId()
                    != id) {

                otherAllocationTotal =
                        otherAllocationTotal
                        + allocation
                                .getAllocationPercentage();
            }
        }

        if (otherAllocationTotal
                + requestedPercentage > 100) {

            throw new RuntimeException(
                    "Employee allocation cannot exceed 100%. "
                    + "Current other allocation: "
                    + otherAllocationTotal
                    + "%. Requested allocation: "
                    + requestedPercentage
                    + "%");
        }

        existingAllocation
                .setAllocationPercentage(
                        requestedPercentage);

        existingAllocation
                .setStartDate(
                        newAllocation
                                .getStartDate());

        existingAllocation
                .setEndDate(
                        newAllocation
                                .getEndDate());

        existingAllocation
                .setStatus(
                        newAllocation
                                .getStatus());

        existingAllocation
                .setBillable(
                        newAllocation
                                .isBillable());

        existingAllocation
                .setEmployee(
                        employee);

        existingAllocation
                .setProject(
                        project);

        Allocation updatedAllocation =
                allocationRepository
                        .save(
                                existingAllocation);

        double newTotal =
                otherAllocationTotal
                + requestedPercentage;

        if (newTotal >= 100.0) {

            employee.setAvailable(
                    false);

        } else {

            employee.setAvailable(
                    true);
        }

        employeeRepository.save(
                employee);

        createAuditLog(
                "UPDATE",
                updatedAllocation.getId(),
                "Admin");

        return updatedAllocation;
    }

    public String removeAllocation(
            int id) {

        Allocation existingAllocation =
                allocationRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Unable to delete allocation because it does not exist"));

        Employee employee =
                existingAllocation
                        .getEmployee();

        int allocationId =
                existingAllocation
                        .getId();

        allocationRepository.delete(
                existingAllocation);

        if (employee != null) {

            double remainingTotal =
                    calculateEmployeeTotalAllocation(
                            employee.getId());

            if (remainingTotal < 100.0) {

                employee.setAvailable(
                        true);

            } else {

                employee.setAvailable(
                        false);
            }

            employeeRepository.save(
                    employee);
        }

        createAuditLog(
                "DELETE",
                allocationId,
                "Admin");

        return "Allocation removed successfully";
    }

    public List<Allocation> getAllocationsByEmployee(
            int employeeId) {

        employeeRepository
                .findById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Employee not found"));

        return allocationRepository
                .findByEmployeeId(
                        employeeId);
    }


    public double getTotalAllocation(
            int employeeId) {

        employeeRepository
                .findById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Employee not found"));

        return calculateEmployeeTotalAllocation(
                employeeId);
    }


    public double getRemainingAllocation(
            int employeeId) {

        double total =
                getTotalAllocation(
                        employeeId);

        return 100.0 - total;
    }

    public List<Allocation> autoAllocateEmployees(
            int requestId) {

       
        ResourceRequest resourceRequest =
                resourceRequestRepository
                        .findById(requestId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Resource request not found"));


        
        if (resourceRequest.getStatus() != null
                && resourceRequest
                        .getStatus()
                        .equalsIgnoreCase(
                                "FULFILLED")) {

            throw new RuntimeException(
                    "Resource request is already fulfilled");
        }


        if (resourceRequest.getStatus() == null
                || !resourceRequest
                        .getStatus()
                        .equalsIgnoreCase(
                                "APPROVED")) {

            throw new RuntimeException(
                    "Resource request must be APPROVED before allocation");
        }

        if (resourceRequest.getProject()
                == null) {

            throw new RuntimeException(
                    "Resource request does not have a project");
        }


        // Find real project
        Project project =
                projectRepository
                        .findById(
                                resourceRequest
                                        .getProject()
                                        .getId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Project not found"));

        String requiredSkill =
                resourceRequest
                        .getRequiredSkill();


   
        if (requiredSkill == null
                || requiredSkill
                        .trim()
                        .isEmpty()) {

            throw new RuntimeException(
                    "Required skill is missing");
        }


      
        int requiredCount =
                resourceRequest
                        .getRequiredCount();


        if (requiredCount <= 0) {

            throw new RuntimeException(
                    "Required count must be greater than 0");
        }


        List<EmployeeSkill> matchingEmployeeSkills =
                employeeSkillRepository
                        .findBySkillSkillNameIgnoreCase(
                                requiredSkill);


       
        if (matchingEmployeeSkills
                .isEmpty()) {

            throw new RuntimeException(
                    "No employees found with skill: "
                    + requiredSkill);
        }


       
        List<Allocation> createdAllocations =
                new ArrayList<>();


        
        for (EmployeeSkill employeeSkill
                : matchingEmployeeSkills) {


            
            if (createdAllocations.size()
                    >= requiredCount) {

                break;
            }


            
            Employee employee =
                    employeeSkill
                            .getEmployee();


            if (employee == null) {

                continue;
            }


           
            if (!employee.isAvailable()) {

                continue;
            }


            
            double currentTotal =
                    calculateEmployeeTotalAllocation(
                            employee.getId());


           
            double remainingPercentage =
                    100.0
                    - currentTotal;


           
            if (remainingPercentage <= 0) {

                employee.setAvailable(
                        false);

                employeeRepository.save(
                        employee);

                continue;
            }


            Allocation allocation =
                    new Allocation();
            allocation.setEmployee(
                    employee);

            allocation.setProject(
                    project);


            allocation.setAllocationPercentage(
                    remainingPercentage);


            
            allocation.setStartDate(
                    LocalDate.now());


         
            allocation.setEndDate(
                    project.getEndDate());


            
            allocation.setStatus(
                    "ACTIVE");


            
            allocation.setBillable(
                    true);


           
            Allocation savedAllocation =
                    allocationRepository
                            .save(
                                    allocation);


            createdAllocations.add(
                    savedAllocation);


          
            employee.setAvailable(
                    false);


           
            employeeRepository.save(
                    employee);


            createAuditLog(
                    "AUTO_ALLOCATE",
                    savedAllocation.getId(),
                    "System");
        }

        if (createdAllocations.size()
                < requiredCount) {

            throw new RuntimeException(
                    "Not enough available employees found with skill: "
                    + requiredSkill
                    + ". Required: "
                    + requiredCount
                    + ", Allocated: "
                    + createdAllocations.size());
        }


        resourceRequest.setStatus(
                "FULFILLED");


        resourceRequestRepository.save(
                resourceRequest);


        createResourceRequestAuditLog(
                "FULFILL",
                resourceRequest.getId(),
                "System");


       
        return createdAllocations;
    }


    private double calculateEmployeeTotalAllocation(
            int employeeId) {

        List<Allocation> allocations =
                allocationRepository
                        .findByEmployeeId(
                                employeeId);

        double total =
                0.0;

        for (Allocation allocation
                : allocations) {

            total =
                    total
                    + allocation
                            .getAllocationPercentage();
        }

        return total;
    }


    private void createAuditLog(
            String action,
            int entityId,
            String performedBy) {

        AuditLog auditLog =
                new AuditLog();

        auditLog.setAction(
                action);

        auditLog.setEntityName(
                "Allocation");

        auditLog.setEntityId(
                entityId);

        auditLog.setPerformedBy(
                performedBy);

        auditLog.setCreatedDate(
                LocalDateTime.now());

        auditLog.setModifiedDate(
                LocalDateTime.now());

        auditLogRepository.save(
                auditLog);
    }


    private void createResourceRequestAuditLog(
            String action,
            int entityId,
            String performedBy) {

        AuditLog auditLog =
                new AuditLog();

        auditLog.setAction(
                action);

        auditLog.setEntityName(
                "ResourceRequest");

        auditLog.setEntityId(
                entityId);

        auditLog.setPerformedBy(
                performedBy);

        auditLog.setCreatedDate(
                LocalDateTime.now());

        auditLog.setModifiedDate(
                LocalDateTime.now());

        auditLogRepository.save(
                auditLog);
    }
}