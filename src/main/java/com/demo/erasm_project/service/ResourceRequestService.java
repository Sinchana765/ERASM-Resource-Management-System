package com.demo.erasm_project.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.erasm_project.entity.AuditLog;
import com.demo.erasm_project.entity.Project;
import com.demo.erasm_project.entity.ResourceRequest;
import com.demo.erasm_project.repository.AuditLogRepository;
import com.demo.erasm_project.repository.ProjectRepository;
import com.demo.erasm_project.repository.ResourceRequestRepository;

@Service
public class ResourceRequestService {

    @Autowired
    private ResourceRequestRepository resourceRequestRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private AuditLogRepository auditLogRepository;


    public ResourceRequest addResourceRequest(
            ResourceRequest resourceRequest) {

        
        if (resourceRequest.getProject() == null) {
            throw new RuntimeException(
                    "Project is required");
        }

        Project existingProject =
                projectRepository
                        .findById(
                                resourceRequest
                                        .getProject()
                                        .getId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Project does not exist"));

   
        if (resourceRequest.getRequiredSkill() == null
                || resourceRequest
                        .getRequiredSkill()
                        .trim()
                        .isEmpty()) {

            throw new RuntimeException(
                    "Required skill cannot be empty");
        }

        // Validate required count
        if (resourceRequest.getRequiredCount() <= 0) {

            throw new RuntimeException(
                    "Required count must be greater than 0");
        }

        resourceRequest.setProject(existingProject);

        if (resourceRequest.getStatus() == null
                || resourceRequest
                        .getStatus()
                        .trim()
                        .isEmpty()) {

            resourceRequest.setStatus("PENDING");
        }

        if (resourceRequest.getRequestedAt() == null) {

            resourceRequest.setRequestedAt(
                    LocalDateTime.now());
        }

        
        ResourceRequest savedRequest =
                resourceRequestRepository.save(
                        resourceRequest);

        AuditLog auditLog = new AuditLog();

        auditLog.setAction("CREATE");
        auditLog.setEntityName("ResourceRequest");
        auditLog.setEntityId(savedRequest.getId());
        auditLog.setPerformedBy("Admin");
        auditLog.setCreatedDate(LocalDateTime.now());
        auditLog.setModifiedDate(LocalDateTime.now());

        auditLogRepository.save(auditLog);

        return savedRequest;
    }

    public List<ResourceRequest> getAllResourceRequests() {

        return resourceRequestRepository.findAll();
    }

    public ResourceRequest getResourceRequest(int id) {

        return resourceRequestRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Resource request with given id does not exist"));
    }

    public ResourceRequest modifyResourceRequest(
            int id,
            ResourceRequest newRequest) {

        ResourceRequest existingRequest =
                resourceRequestRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Unable to find resource request"));

        if (newRequest.getRequiredSkill() == null
                || newRequest
                        .getRequiredSkill()
                        .trim()
                        .isEmpty()) {

            throw new RuntimeException(
                    "Required skill cannot be empty");
        }

        if (newRequest.getRequiredCount() <= 0) {

            throw new RuntimeException(
                    "Required count must be greater than 0");
        }

        existingRequest.setRequiredSkill(
                newRequest.getRequiredSkill());

        existingRequest.setRequiredCount(
                newRequest.getRequiredCount());

        
        if (newRequest.getStatus() != null
                && !newRequest
                        .getStatus()
                        .trim()
                        .isEmpty()) {

            existingRequest.setStatus(
                    newRequest.getStatus());
        }

       
        if (newRequest.getRequestedAt() != null) {

            existingRequest.setRequestedAt(
                    newRequest.getRequestedAt());
        }

       
        if (newRequest.getProject() != null) {

            Project existingProject =
                    projectRepository
                            .findById(
                                    newRequest
                                            .getProject()
                                            .getId())
                            .orElseThrow(() ->
                                    new RuntimeException(
                                            "Project does not exist"));

            existingRequest.setProject(
                    existingProject);
        }

        ResourceRequest updatedRequest =
                resourceRequestRepository.save(
                        existingRequest);

        AuditLog auditLog = new AuditLog();

        auditLog.setAction("UPDATE");
        auditLog.setEntityName("ResourceRequest");
        auditLog.setEntityId(updatedRequest.getId());
        auditLog.setPerformedBy("Admin");
        auditLog.setCreatedDate(LocalDateTime.now());
        auditLog.setModifiedDate(LocalDateTime.now());

        auditLogRepository.save(auditLog);

        return updatedRequest;
    }


    public ResourceRequest approveResourceRequest(
            int id) {

        ResourceRequest existingRequest =
                resourceRequestRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Resource request not found"));

        existingRequest.setStatus("APPROVED");

        ResourceRequest approvedRequest =
                resourceRequestRepository.save(
                        existingRequest);

        AuditLog auditLog = new AuditLog();

        auditLog.setAction("APPROVE");
        auditLog.setEntityName("ResourceRequest");
        auditLog.setEntityId(approvedRequest.getId());
        auditLog.setPerformedBy("Admin");
        auditLog.setCreatedDate(LocalDateTime.now());
        auditLog.setModifiedDate(LocalDateTime.now());

        auditLogRepository.save(auditLog);

        return approvedRequest;
    }

    public ResourceRequest rejectResourceRequest(
            int id) {

        ResourceRequest existingRequest =
                resourceRequestRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Resource request not found"));

        existingRequest.setStatus("REJECTED");

        ResourceRequest rejectedRequest =
                resourceRequestRepository.save(
                        existingRequest);

        AuditLog auditLog = new AuditLog();

        auditLog.setAction("REJECT");
        auditLog.setEntityName("ResourceRequest");
        auditLog.setEntityId(rejectedRequest.getId());
        auditLog.setPerformedBy("Admin");
        auditLog.setCreatedDate(LocalDateTime.now());
        auditLog.setModifiedDate(LocalDateTime.now());

        auditLogRepository.save(auditLog);

        return rejectedRequest;
    }


    public String removeResourceRequest(int id) {

        ResourceRequest existingRequest =
                resourceRequestRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Unable to delete resource request because it does not exist"));

        int requestId =
                existingRequest.getId();

        resourceRequestRepository.delete(
                existingRequest);

        
        AuditLog auditLog = new AuditLog();

        auditLog.setAction("DELETE");
        auditLog.setEntityName("ResourceRequest");
        auditLog.setEntityId(requestId);
        auditLog.setPerformedBy("Admin");
        auditLog.setCreatedDate(LocalDateTime.now());
        auditLog.setModifiedDate(LocalDateTime.now());

        auditLogRepository.save(auditLog);

        return "Resource request removed successfully";
    }
}