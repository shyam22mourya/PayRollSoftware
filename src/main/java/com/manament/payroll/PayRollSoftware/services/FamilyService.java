package com.manament.payroll.PayRollSoftware.services;

import com.manament.payroll.PayRollSoftware.entities.Education;
import com.manament.payroll.PayRollSoftware.entities.Family;

import java.util.List;

public interface FamilyService{
    Family save(Family family);
    List<Family> getAll();
    Family getById(Long id);
    Family update(Long id, Family family);
    void delete(Long id);
}