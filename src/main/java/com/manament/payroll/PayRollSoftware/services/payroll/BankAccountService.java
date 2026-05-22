package com.manament.payroll.PayRollSoftware.services.payroll;
import com.manament.payroll.PayRollSoftware.models.Dtos.BankAccountDto;

import java.util.List;

public interface BankAccountService{
    BankAccountDto save(BankAccountDto companyAddress);
    List<BankAccountDto> getAll();
    BankAccountDto getById(Long id);
    BankAccountDto update(Long id, BankAccountDto companyAddress);
    void delete(Long id);
}