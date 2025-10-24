package com.devsenior.hr.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.hr.Entity.Region;

public interface RegionRepository extends JpaRepository<Region, Integer>{
    
}
