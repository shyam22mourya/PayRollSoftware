package com.manament.payroll.PayRollSoftware.services.company;
import com.manament.payroll.PayRollSoftware.entities.company.Company;
import com.manament.payroll.PayRollSoftware.entities.company.CompanyAddress;
import com.manament.payroll.PayRollSoftware.models.Dtos.company.CompanyDto;

import java.util.List;

public interface CompanyService{
    CompanyDto save(CompanyDto company);
    List<CompanyDto> getAll();
    CompanyDto getById(Long id);
    CompanyDto update(Long id, CompanyDto companyAddress);
    void delete(Long id);
}