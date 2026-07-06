package com.demo.erasm_project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.demo.erasm_project.entity.AuditLog;
import com.demo.erasm_project.service.AuditLogService;

@RestController
@RequestMapping("/audit-logs")
public class AuditLogController {

    @Autowired
    private AuditLogService auditLogService;

    @PostMapping
    public AuditLog addAuditLog(
            @RequestBody AuditLog auditLog) {

        return auditLogService.addAuditLog(auditLog);
    }

    @GetMapping
    public List<AuditLog> getAllAuditLogs() {

        return auditLogService.getAllAuditLogs();
    }

    @GetMapping("/{id}")
    public AuditLog getAuditLog(
            @PathVariable int id) {

        return auditLogService.getAuditLog(id);
    }

    @PutMapping("/{id}")
    public AuditLog modifyAuditLog(
            @PathVariable int id,
            @RequestBody AuditLog auditLog) {

        return auditLogService.modifyAuditLog(id, auditLog);
    }

    @DeleteMapping("/{id}")
    public String removeAuditLog(
            @PathVariable int id) {

        return auditLogService.removeAuditLog(id);
    }
}