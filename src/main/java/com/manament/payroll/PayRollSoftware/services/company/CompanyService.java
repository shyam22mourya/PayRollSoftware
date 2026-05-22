package com.manament.payroll.PayRollSoftware.services.company;
import com.manament.payroll.PayRollSoftware.entities.company.Company;
import com.manament.payroll.PayRollSoftware.entities.company.CompanyAddress;

import java.util.List;

public interface CompanyService{
    Company save(Company company);
    List<Company> getAll();
    Company getById(Long id);
    Company update(Long id, Company companyAddress);
    void delete(Long id);
}