package com.devsenior.hr.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.devsenior.hr.Entity.Employe;
import com.devsenior.hr.repository.EmployeeRepository;
import com.devsenior.hr.services.ReportService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ReportServiceImpl implements ReportService{

    private final EmployeeRepository employeeRepository;
    
    public List<Employe> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public List<Employe> getEmployeesByDepartment( String department) {
        return employeeRepository.findAllByDepartmentId(Integer.valueOf(department));
    }

    public List<Employe> getEmployeesByCountry( String id) {
        return employeeRepository.findAllByCountryId(id);
    }
}
