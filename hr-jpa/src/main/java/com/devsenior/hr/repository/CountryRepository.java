package com.devsenior.hr.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.hr.Entity.Country;

public interface CountryRepository extends JpaRepository<Country, String>{

    

}
