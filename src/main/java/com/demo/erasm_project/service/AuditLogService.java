package com.demo.erasm_project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.erasm_project.entity.AuditLog;
import com.demo.erasm_project.repository.AuditLogRepository;

@Service
public class AuditLogService {

	@Autowired
	private AuditLogRepository auditLogRepository;

	public AuditLog addAuditLog(AuditLog auditLog) {
		return auditLogRepository.save(auditLog);
	}

	public List<AuditLog> getAllAuditLogs() {
		return auditLogRepository.findAll();
	}

	public AuditLog getAuditLog(int id) {
		AuditLog existingAuditLog =
				auditLogRepository.findById(id).orElse(null);

		if (existingAuditLog == null) {
			throw new RuntimeException(
					"Audit log with given id does not exist");
		}

		return existingAuditLog;
	}

	public AuditLog modifyAuditLog(
			int id, AuditLog newAuditLog) {

		AuditLog existingAuditLog =
				auditLogRepository.findById(id).orElse(null);

		if (existingAuditLog == null) {
			throw new RuntimeException(
					"Unable to find audit log");
		}

		existingAuditLog.setAction(
				newAuditLog.getAction());

		existingAuditLog.setEntityName(
				newAuditLog.getEntityName());

		existingAuditLog.setEntityId(
				newAuditLog.getEntityId());

		existingAuditLog.setPerformedBy(
				newAuditLog.getPerformedBy());

		existingAuditLog.setCreatedDate(
				newAuditLog.getCreatedDate());

		existingAuditLog.setModifiedDate(
				newAuditLog.getModifiedDate());

		return auditLogRepository.save(existingAuditLog);
	}

	public String removeAuditLog(int id) {
		AuditLog existingAuditLog =
				auditLogRepository.findById(id).orElse(null);

		if (existingAuditLog == null) {
			throw new RuntimeException(
					"Unable to delete audit log because it does not exist");
		}

		auditLogRepository.deleteById(id);

		return "Audit log removed successfully";
	}
}