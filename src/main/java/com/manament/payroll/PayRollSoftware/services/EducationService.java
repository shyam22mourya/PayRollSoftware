package com.manament.payroll.PayRollSoftware.services;

import com.manament.payroll.PayRollSoftware.entities.Education;
import com.manament.payroll.PayRollSoftware.models.Dtos.EducationDto;

import java.util.List;

public interface EducationService{
    EducationDto save(EducationDto education);
    List<EducationDto> getAll();
    EducationDto getById(Long id);
    EducationDto update(Long id, EducationDto education);
    void delete(Long id);
}