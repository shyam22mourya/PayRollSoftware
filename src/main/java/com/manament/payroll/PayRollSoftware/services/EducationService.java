package com.manament.payroll.PayRollSoftware.services;

import com.manament.payroll.PayRollSoftware.entities.Education;

import java.util.List;

public interface EducationService{
    Education save(Education education);
    List<Education> getAll();
    Education getById(Long id);
    Education update(Long id, Education education);
    void delete(Long id);
}