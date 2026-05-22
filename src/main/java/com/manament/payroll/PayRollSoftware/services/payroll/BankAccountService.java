package com.manament.payroll.PayRollSoftware.services.payroll;

import com.manament.payroll.PayRollSoftware.entities.payroll.BankAccount;

import java.util.List;

public interface BankAccountService{
    BankAccount save(BankAccount companyAddress);
    List<BankAccount> getAll();
    BankAccount getById(Long id);
    BankAccount update(Long id, BankAccount companyAddress);
    void delete(Long id);
}