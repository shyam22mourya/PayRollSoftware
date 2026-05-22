package com.manament.payroll.PayRollSoftware.services.company;
import com.manament.payroll.PayRollSoftware.entities.company.CompanyAddress;
import com.manament.payroll.PayRollSoftware.entities.company.CompanyPolicy;

import java.util.List;

public interface CompanyPolicyService{
    CompanyPolicy save(CompanyPolicy companyPolicy);
    List<CompanyPolicy> getAll();
    CompanyPolicy getById(Long id);
    CompanyPolicy update(Long id, CompanyPolicy companyPolicy);
    void delete(Long id);
}