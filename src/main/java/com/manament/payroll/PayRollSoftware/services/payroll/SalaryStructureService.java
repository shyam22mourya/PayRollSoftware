package com.manament.payroll.PayRollSoftware.services.payroll;
import com.manament.payroll.PayRollSoftware.entities.payroll.SalaryStructure;

import java.util.List;

public interface SalaryStructureService{
    SalaryStructure save(SalaryStructure companyAddress);
    List<SalaryStructure> getAll();
    SalaryStructure getById(Long id);
    SalaryStructure update(Long id, SalaryStructure companyAddress);
    void delete(Long id);
}