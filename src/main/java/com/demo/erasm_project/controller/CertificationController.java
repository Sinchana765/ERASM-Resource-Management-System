package com.demo.erasm_project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.erasm_project.entity.Certification;
import com.demo.erasm_project.service.CertificationService;

@RestController
@RequestMapping("/certifications")
public class CertificationController {

    @Autowired
    private CertificationService certificationService;

    @PostMapping
    public Certification addCertification(
            @RequestBody Certification certification) {

        return certificationService
                .addCertification(certification);
    }

    @GetMapping
    public List<Certification> getAllCertifications() {

        return certificationService
                .getAllCertifications();
    }

    @GetMapping("/{id}")
    public Certification getCertification(
            @PathVariable int id) {

        return certificationService
                .getCertification(id);
    }

    @PutMapping("/{id}")
    public Certification modifyCertification(
            @PathVariable int id,
            @RequestBody Certification certification) {

        return certificationService
                .modifyCertification(id, certification);
    }

    @DeleteMapping("/{id}")
    public String removeCertification(
            @PathVariable int id) {

        return certificationService
                .removeCertification(id);
    }
}