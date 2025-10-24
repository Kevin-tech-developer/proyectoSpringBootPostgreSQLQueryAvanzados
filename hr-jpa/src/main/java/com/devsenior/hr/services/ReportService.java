package com.devsenior.hr.services;

import java.util.List;

import com.devsenior.hr.Entity.Employe;

public interface ReportService {

    List<Employe> getAllEmployees();
    List<Employe> getEmployeesByDepartment(String department) ;
    List<Employe> getEmployeesByCountry(String id) ;

    
}
