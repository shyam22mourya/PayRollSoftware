package com.manament.payroll.PayRollSoftware.services;

import com.manament.payroll.PayRollSoftware.entities.Education;
import com.manament.payroll.PayRollSoftware.entities.Family;
import com.manament.payroll.PayRollSoftware.models.Dtos.FamilyDto;

import java.util.List;

public interface FamilyService{
    FamilyDto save(FamilyDto family);
    List<FamilyDto> getAll();
    FamilyDto getById(Long id);
    FamilyDto update(Long id, FamilyDto family);
    void delete(Long id);
}