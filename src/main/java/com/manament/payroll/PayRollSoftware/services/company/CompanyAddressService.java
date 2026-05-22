package com.manament.payroll.PayRollSoftware.services.company;
import com.manament.payroll.PayRollSoftware.entities.company.CompanyAddress;

import java.util.List;

public interface CompanyAddressService{
    CompanyAddress save(CompanyAddress companyAddress);
    List<CompanyAddress> getAll();
    CompanyAddress getById(Long id);
    CompanyAddress update(Long id, CompanyAddress companyAddress);
    void delete(Long id);
}