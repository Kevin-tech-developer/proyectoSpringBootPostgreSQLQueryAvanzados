package com.devsenior.hr.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.hr.Entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Integer>{
    
}
