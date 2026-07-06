package com.demo.erasm_project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.demo.erasm_project.entity.ResourceRequest;
import com.demo.erasm_project.service.ResourceRequestService;

@RestController
@RequestMapping("/resource-requests")
public class ResourceRequestController {

    @Autowired
    private ResourceRequestService resourceRequestService;

    @PostMapping
    public ResourceRequest addResourceRequest(
            @RequestBody ResourceRequest resourceRequest) {

        return resourceRequestService
                .addResourceRequest(resourceRequest);
    }


    @GetMapping
    public List<ResourceRequest> getAllResourceRequests() {

        return resourceRequestService
                .getAllResourceRequests();
    }


    // GET RESOURCE REQUEST BY ID
    @GetMapping("/{id}")
    public ResourceRequest getResourceRequest(
            @PathVariable int id) {

        return resourceRequestService
                .getResourceRequest(id);
    }

    @PutMapping("/{id}")
    public ResourceRequest modifyResourceRequest(
            @PathVariable int id,
            @RequestBody ResourceRequest resourceRequest) {

        return resourceRequestService
                .modifyResourceRequest(
                        id,
                        resourceRequest);
    }


    @PutMapping("/{id}/approve")
    public ResourceRequest approveResourceRequest(
            @PathVariable int id) {

        return resourceRequestService
                .approveResourceRequest(id);
    }

    @PutMapping("/{id}/reject")
    public ResourceRequest rejectResourceRequest(
            @PathVariable int id) {

        return resourceRequestService
                .rejectResourceRequest(id);
    }

    @DeleteMapping("/{id}")
    public String removeResourceRequest(
            @PathVariable int id) {

        return resourceRequestService
                .removeResourceRequest(id);
    }
}