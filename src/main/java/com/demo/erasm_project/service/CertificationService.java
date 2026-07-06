package com.demo.erasm_project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.erasm_project.entity.Certification;
import com.demo.erasm_project.entity.Employee;
import com.demo.erasm_project.repository.CertificationRepository;
import com.demo.erasm_project.repository.EmployeeRepository;

@Service
public class CertificationService {

	@Autowired
	private CertificationRepository certificationRepository;

	@Autowired
	private EmployeeRepository employeeRepository;

	public Certification addCertification(
			Certification certification) {

		if (certification.getEmployee() == null) {
			throw new RuntimeException(
					"Employee is required");
		}

		int employeeId =
				certification.getEmployee().getId();

		Employee existingEmployee =
				employeeRepository.findById(employeeId)
				.orElse(null);

		if (existingEmployee == null) {
			throw new RuntimeException(
					"Employee with given id does not exist");
		}

		certification.setEmployee(existingEmployee);

		return certificationRepository.save(certification);
	}

	public List<Certification> getAllCertifications() {
		return certificationRepository.findAll();
	}

	public Certification getCertification(int id) {

		Certification existingCertification =
				certificationRepository.findById(id)
				.orElse(null);

		if (existingCertification == null) {
			throw new RuntimeException(
					"Certification with given id does not exist");
		}

		return existingCertification;
	}

	public Certification modifyCertification(
			int id,
			Certification newCertification) {

		Certification existingCertification =
				certificationRepository.findById(id)
				.orElse(null);

		if (existingCertification == null) {
			throw new RuntimeException(
					"Unable to find certification");
		}

		existingCertification.setCertificationName(
				newCertification.getCertificationName());

		existingCertification.setIssuingOrganization(
				newCertification.getIssuingOrganization());

		existingCertification.setIssueDate(
				newCertification.getIssueDate());

		existingCertification.setExpiryDate(
				newCertification.getExpiryDate());

		if (newCertification.getEmployee() != null) {

			int employeeId =
					newCertification.getEmployee().getId();

			Employee existingEmployee =
					employeeRepository.findById(employeeId)
						.orElse(null);

			if (existingEmployee == null) {
				throw new RuntimeException(
						"Employee with given id does not exist");
			}

			existingCertification.setEmployee(
					existingEmployee);
		}

		return certificationRepository.save(
				existingCertification);
	}

	public String removeCertification(int id) {

		Certification existingCertification =
				certificationRepository.findById(id)
					.orElse(null);

		if (existingCertification == null) {
			throw new RuntimeException(
					"Unable to delete certification because it does not exist");
		}

		certificationRepository.deleteById(id);

		return "Certification removed successfully";
	}
}