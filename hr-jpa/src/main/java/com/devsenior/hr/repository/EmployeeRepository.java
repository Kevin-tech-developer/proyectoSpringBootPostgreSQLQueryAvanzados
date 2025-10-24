package com.devsenior.hr.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.devsenior.hr.Entity.Employe;

public interface EmployeeRepository extends JpaRepository<Employe, Integer>{
    
    List<Employe> findAllByDepartmentId(Integer department);
    List<Employe> findAllByDepartmentLocationsCountryId(String id);

    /*@Query(value = """
        SELECT E.*
        FROM Employees e 
        JOIN departments D USING(department_id)
        JOIN locations L USING(location_id)
        JOIN countries C USING(country_id)
        WHERE C.country_id = :id
            
            """, nativeQuery = true)*/
    @Query("SELECT t FROM Employe t JOIN t.department d JOIN d.locations l JOIN l.country c WHERE c.id = :id")
    List<Employe> findAllByCountryId(String id);

    //ejemplo de  SQL native
    /*@Query(value= """
        SELECT E 
        FROM Employees E
        JOIN deparment d USING(department_id)
        JOIN locations l USING(location_id)
        JOIN countries C USING(country_id)
        WHERE C.country_id = :id
 
            """, nativeQuery=true)
    List<Employe> findAllByC(String id);*/
}
