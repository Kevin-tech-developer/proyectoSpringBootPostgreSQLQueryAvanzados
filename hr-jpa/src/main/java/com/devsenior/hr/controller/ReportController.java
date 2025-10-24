package com.devsenior.hr.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.hr.Entity.Employe;
import com.devsenior.hr.services.ReportService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;




@RequiredArgsConstructor
@RestController
@RequestMapping("/api/hr/reports")
public class ReportController {
    
    private final ReportService reportService;


    @GetMapping("/employees")
    public List<Employe> getAllEmployees() {
        return reportService.getAllEmployees();
    }

    @GetMapping("/employees/department")
    public List<Employe> getEmployeesByDepartment(@RequestParam String id) {
        return reportService.getEmployeesByDepartment(id);
    }

    @GetMapping("/employees/country")
    public List<Employe> getEmployeesByCountry(@RequestParam String id) {
        return reportService.getEmployeesByCountry(id);
    }
    
    
}
