package com.manament.payroll.PayRollSoftware.services.payroll;
import com.manament.payroll.PayRollSoftware.entities.payroll.SalaryStructure;
import com.manament.payroll.PayRollSoftware.models.Dtos.SalaryStructureDto;

import java.util.List;

public interface SalaryStructureService{
    SalaryStructureDto save(SalaryStructureDto companyAddress);
    List<SalaryStructureDto> getAll();
    SalaryStructureDto getById(Long id);
    SalaryStructureDto update(Long id, SalaryStructureDto companyAddress);
    void delete(Long id);
}