package com.demo.erasm_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.erasm_project.entity.Certification;

@Repository
public interface CertificationRepository extends JpaRepository<Certification, Integer> {

}