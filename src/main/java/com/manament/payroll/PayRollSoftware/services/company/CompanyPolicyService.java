package com.manament.payroll.PayRollSoftware.services.company;
import com.manament.payroll.PayRollSoftware.entities.company.CompanyAddress;
import com.manament.payroll.PayRollSoftware.entities.company.CompanyPolicy;
import com.manament.payroll.PayRollSoftware.models.Dtos.company.CompanyPolicyDto;

import java.util.List;

public interface CompanyPolicyService{
    CompanyPolicyDto save(CompanyPolicyDto companyPolicy);
    List<CompanyPolicyDto> getAll();
    CompanyPolicyDto getById(Long id);
    CompanyPolicyDto update(Long id, CompanyPolicyDto companyPolicy);
    void delete(Long id);
}