package com.manament.payroll.PayRollSoftware.services.company;
import com.manament.payroll.PayRollSoftware.models.Dtos.company.CompanyAddressDto;

import java.util.List;

public interface CompanyAddressService{
    CompanyAddressDto save(CompanyAddressDto companyAddress);
    List<CompanyAddressDto> getAll();
    CompanyAddressDto getById(Long id);
    CompanyAddressDto update(Long id, CompanyAddressDto companyAddress);
    void delete(Long id);
}