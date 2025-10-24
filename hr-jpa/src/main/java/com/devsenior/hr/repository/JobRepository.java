package com.devsenior.hr.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.hr.Entity.Job;

public interface JobRepository extends JpaRepository<Job, Integer>{
    
}
