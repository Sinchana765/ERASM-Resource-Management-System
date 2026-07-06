package com.demo.erasm_project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.erasm_project.entity.Allocation;

@Repository
public interface AllocationRepository
        extends JpaRepository<Allocation, Integer> {

    List<Allocation> findByEmployeeId(int employeeId);
}