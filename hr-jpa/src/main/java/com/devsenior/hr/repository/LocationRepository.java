package com.devsenior.hr.repository;




import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.hr.Entity.Locations;

public interface LocationRepository extends JpaRepository<Locations, Integer>{
    
}
